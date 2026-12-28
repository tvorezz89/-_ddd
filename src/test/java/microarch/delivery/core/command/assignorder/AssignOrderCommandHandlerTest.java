package microarch.delivery.core.command.assignorder;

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

import microarch.delivery.core.domain.service.DispatchService;

@ExtendWith(MockitoExtension.class)
class AssignOrderCommandHandlerTest {
    @Mock private OrderRepository orderRepository;
    @Mock private CourierRepository courierRepository;
    @Mock private DispatchService dispatchService;
    @InjectMocks
    private AssignOrderCommandHandler handler;

    @Test
    void shouldAssignOrderToCourier() {
        var order = Order.create(UUID.randomUUID(), Location.create(2, 2), Volume.create(5));
        var courier = Courier.create(Location.create(1, 1), "Alex");
        var couriers = List.of(courier);
        when(orderRepository.findAnyCreated()).thenReturn(Optional.of(order));
        when(courierRepository.getAll()).thenReturn(couriers);
        when(dispatchService.dispatch(order, couriers)).thenReturn(courier);

        handler.handle(mock(AssignOrderCommand.class));

        assertThat(order.getStatus()).isEqualTo(OrderStatus.ASSIGNED);
        assertThat(courier.getAssignments()).singleElement().satisfies(assignment -> {
            assertThat(assignment.getOrderId()).isEqualTo(order.getId());
            assertThat(assignment.getStatus()).isEqualTo(Status.ASSIGNED);
        });
        verify(courierRepository).update(courier);
        verify(orderRepository).update(order);
    }

    @Test
    void shouldFailWhenCreatedOrderNotFound() {
        when(orderRepository.findAnyCreated()).thenReturn(Optional.empty());

        assertThatThrownBy(() -> handler.handle(mock(AssignOrderCommand.class)))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Created order not found");
        verifyNoInteractions(courierRepository, dispatchService);
        verify(orderRepository, never()).update(any());
    }

    @Test
    void shouldNotUpdateRepositoriesWhenCourierCannotTakeOrder() {
        var order = Order.create(UUID.randomUUID(), Location.create(2, 2), Volume.create(21));
        var courier = Courier.create(Location.create(1, 1), "Alex");
        var couriers = List.of(courier);
        when(orderRepository.findAnyCreated()).thenReturn(Optional.of(order));
        when(courierRepository.getAll()).thenReturn(couriers);
        when(dispatchService.dispatch(order, couriers)).thenReturn(courier);

        assertThatThrownBy(() -> handler.handle(mock(AssignOrderCommand.class)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(order.getStatus()).isEqualTo(OrderStatus.CREATED);
        assertThat(courier.getAssignments()).isEmpty();
        verify(courierRepository, never()).update(any());
        verify(orderRepository, never()).update(any());
    }
}
