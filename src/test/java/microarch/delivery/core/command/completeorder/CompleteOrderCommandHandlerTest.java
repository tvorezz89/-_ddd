package microarch.delivery.core.command.completeorder;

import microarch.delivery.core.domain.model.*;
import microarch.delivery.core.domain.model.aggregate.*;
import microarch.delivery.core.ports.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

import libs.errs.ConflictException;
import libs.errs.NotFoundCourierException;

@ExtendWith(MockitoExtension.class)
class CompleteOrderCommandHandlerTest {
    @Mock private CourierRepository courierRepository;
    @Mock private OrderRepository orderRepository;
    @InjectMocks
    private CompleteOrderCommandHandler handler;

    @Test
    void shouldCompleteOrderAndAssignment() {
        var order = Order.create(UUID.randomUUID(), Location.create(1, 2), Volume.create(5));
        var courier = Courier.create(Location.create(1, 1), "Alex");
        courier.takeOrder(order);
        order.assign();
        var command = commandFor(courier, order);

        handler.handle(command);

        assertThat(order.getStatus()).isEqualTo(OrderStatus.COMPLETED);
        assertThat(courier.getAssignments()).singleElement()
                .satisfies(a -> assertThat(a.getStatus()).isEqualTo(Status.COMPLETED));
        assertThat(courier.calcCurrentVolume().getAmount()).isZero();
        verify(courierRepository).update(courier);
        verify(orderRepository).update(order);
    }

    @Test
    void shouldFailWhenCourierNotFound() {
        var id = UUID.randomUUID();
        var command = mock(CompleteOrderCommand.class);
        when(command.courierId()).thenReturn(id);
        when(courierRepository.getById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> handler.handle(command))
                .isInstanceOf(NotFoundCourierException.class);
        verifyNoInteractions(orderRepository);
        verify(courierRepository, never()).update(any());
    }

    @Test
    void shouldRejectCompletionWhenCourierIsTooFar() {
        var order = Order.create(UUID.randomUUID(), Location.create(3, 3), Volume.create(5));
        var courier = Courier.create(Location.create(1, 1), "Alex");
        courier.takeOrder(order);
        order.assign();
        var command = commandFor(courier, order);

        assertThatThrownBy(() -> handler.handle(command))
                .isInstanceOf(ConflictException.class);
        assertThat(order.getStatus()).isEqualTo(OrderStatus.ASSIGNED);
        assertThat(courier.getAssignments()).singleElement()
                .satisfies(a -> assertThat(a.getStatus()).isEqualTo(Status.ASSIGNED));
        verify(courierRepository, never()).update(any());
        verify(orderRepository, never()).update(any());
    }

    private CompleteOrderCommand commandFor(Courier courier, Order order) {
        var command = mock(CompleteOrderCommand.class);
        when(command.courierId()).thenReturn(courier.getId());
        when(command.orderId()).thenReturn(order.getId());
        when(courierRepository.getById(courier.getId())).thenReturn(Optional.of(courier));
        when(orderRepository.findById(order.getId())).thenReturn(Optional.of(order));
        return command;
    }
}
