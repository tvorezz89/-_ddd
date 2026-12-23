package microarch.delivery.core.query.getallcouriers;

import microarch.delivery.core.domain.model.*;
import microarch.delivery.core.domain.model.aggregate.*;
import microarch.delivery.core.ports.*;
import microarch.delivery.core.query.getallcouriers.CourierDto;
import microarch.delivery.core.query.getallcouriers.GetAllCouriersQuery;
import microarch.delivery.core.query.getallcouriers.GetAllCouriersQueryHandler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class GetAllCouriersQueryHandlerTest {
    @Mock private CourierRepository courierRepository;
    @InjectMocks
    private GetAllCouriersQueryHandler handler;

    @Test
    void shouldMapEntitiesToDtos() {
        var first = Courier.create(Location.create(2, 3), "Alex");
        var second = Courier.create(Location.create(4, 5), "Max");
        when(courierRepository.getAll()).thenReturn(List.of(first, second));

        var result = handler.handle(mock(GetAllCouriersQuery.class));

        assertThat(result).usingRecursiveComparison().isEqualTo(List.of(
                new CourierDto(first.getId(), "Alex", 2, 3),
                new CourierDto(second.getId(), "Max", 4, 5)));
        verify(courierRepository).getAll();
    }

    @Test
    void shouldReturnEmptyList() {
        when(courierRepository.getAll()).thenReturn(List.of());

        assertThat(handler.handle(mock(GetAllCouriersQuery.class))).isEmpty();
        verify(courierRepository).getAll();
    }
}
