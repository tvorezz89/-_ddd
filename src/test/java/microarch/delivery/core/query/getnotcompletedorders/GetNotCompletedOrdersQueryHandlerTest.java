package microarch.delivery.core.query.getnotcompletedorders;

import microarch.delivery.core.domain.model.*;
import microarch.delivery.core.domain.model.aggregate.*;
import microarch.delivery.core.ports.*;
import microarch.delivery.core.query.getnotcompletedorders.GetNotCompletedOrdersQuery;
import microarch.delivery.core.query.getnotcompletedorders.GetNotCompletedOrdersQueryHandler;
import microarch.delivery.core.query.getnotcompletedorders.OrderDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class GetNotCompletedOrdersQueryHandlerTest {
    @Mock private OrderRepository orderRepository;
    @InjectMocks
    private GetNotCompletedOrdersQueryHandler handler;

    @Test
    void shouldMapEntitiesToDtos() {
        var first = Order.create(UUID.randomUUID(), Location.create(2, 3), Volume.create(5));
        var second = Order.create(UUID.randomUUID(), Location.create(4, 5), Volume.create(5));
        when(orderRepository.findAllNotCompleted()).thenReturn(List.of(first, second));

        var result = handler.handle(mock(GetNotCompletedOrdersQuery.class));

        assertThat(result).usingRecursiveComparison().isEqualTo(List.of(
                new OrderDto(first.getId(), 2, 3),
                new OrderDto(second.getId(), 4, 5)));
        verify(orderRepository).findAllNotCompleted();
    }

    @Test
    void shouldReturnEmptyList() {
        when(orderRepository.findAllNotCompleted()).thenReturn(List.of());

        assertThat(handler.handle(mock(GetNotCompletedOrdersQuery.class))).isEmpty();
        verify(orderRepository).findAllNotCompleted();
    }
}
