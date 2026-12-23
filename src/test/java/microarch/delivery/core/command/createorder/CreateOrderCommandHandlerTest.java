package microarch.delivery.core.command.createorder;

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

@ExtendWith(MockitoExtension.class)
class CreateOrderCommandHandlerTest {
    @Mock private OrderRepository orderRepository;
    @InjectMocks
    private CreateOrderCommandHandler handler;

    @Test
    void shouldCreateOrder() {
        var id = UUID.randomUUID();
        var command = mock(CreateOrderCommand.class);
        when(command.orderId()).thenReturn(id);
        when(command.volume()).thenReturn(5);

        handler.handle(command);

        var captor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).add(captor.capture());
        var order = captor.getValue();
        assertThat(order.getId()).isEqualTo(id);
        assertThat(order.getStatus()).isEqualTo(OrderStatus.CREATED);
        assertThat(order.getLocation()).isEqualTo(Location.create(1, 1));
        assertThat(order.getVolume().getAmount()).isEqualTo(5.0);
    }

    @Test
    void shouldRejectNegativeVolume() {
        var command = mock(CreateOrderCommand.class);
        when(command.volume()).thenReturn(-1);

        assertThatThrownBy(() -> handler.handle(command))
                .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(orderRepository);
    }
}
