package microarch.delivery.core.application;

import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.Volume;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.domain.service.DispatchService;
import microarch.delivery.core.ports.CourierRepository;
import microarch.delivery.core.ports.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.mockito.Mockito.only;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AssignOrderUseCaseTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private CourierRepository courierRepository;
    @InjectMocks
    private AssignOrderUseCase assignOrderUseCase;

    @Test
    void execute_success() {
        Order order = Order
                .create(UUID.randomUUID(), Location.create(5, 5), Volume.create(5));
        Courier courier = Courier.create(Location.create(1, 1), "here");

        assignOrderUseCase.execute(order, courier);

        verify(orderRepository, only()).update(order);
        verify(courierRepository, only()).update(courier);
    }
}