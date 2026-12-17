package microarch.delivery.core.domain.service;

import libs.errs.EmptyCouriersException;
import libs.errs.NoAvailableCourierException;
import libs.errs.WrongStatusException;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.OrderStatus;
import microarch.delivery.core.domain.model.Volume;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.domain.model.aggregate.Order;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DispatchServiceTest {
    private final DispatchService dispatchService = new DispatchService();

    @Test
    void shouldDispatchOrderToNearestCourier() {
        Order order = Order
                .create(UUID.randomUUID(), Location.create(5, 5), Volume.create(5));
        Courier farCourier = Courier.create(Location.create(1, 1), "Far");
        Courier nearCourier = Courier.create(Location.create(5, 4), "Near");
        Courier winner = dispatchService.dispatch(order, List.of(farCourier, nearCourier));
        assertEquals(nearCourier, winner);
        assertEquals(OrderStatus.ASSIGNED, order.getStatus());
        assertEquals(1, nearCourier.getAssignments().size());
        assertEquals(0, farCourier.getAssignments().size());
    }

    @Test
    void shouldIgnoreOverloadedCouriers() {
        Courier overloadedCourier = Courier.create(Location.create(5, 5), "Overloaded");
        overloadedCourier.takeOrder(Order
                .create(UUID.randomUUID(), Location.create(1, 1), Volume.create(20)));
        Courier availableCourier = Courier.create(Location.create(10, 10), "Available");
        Order order = Order
                .create(UUID.randomUUID(), Location.create(5, 5), Volume.create(1));
        Courier winner = dispatchService.dispatch(order, List.of(overloadedCourier, availableCourier));
        assertEquals(availableCourier, winner);
        assertEquals(OrderStatus.ASSIGNED, order.getStatus());
    }

    @Test
    void shouldThrowWhenNoAvailableCouriers() {
        Order order = Order
                .create(UUID.randomUUID(), Location.create(5, 5), Volume.create(1));
        Courier overloadedCourier = Courier.create(Location.create(5, 5), "Overloaded");
        overloadedCourier.takeOrder(Order
                .create(UUID.randomUUID(), Location.create(1, 1), Volume.create(20)));
        assertThrows(NoAvailableCourierException.class, () -> dispatchService.dispatch(order, List.of(overloadedCourier)));
    }

    @Test
    void shouldThrowWhenEmptyCouriers() {
        Order order = Order
                .create(UUID.randomUUID(), Location.create(5, 5), Volume.create(1));
        assertThrows(EmptyCouriersException.class, () -> dispatchService.dispatch(order, List.of()));
    }

    @Test
    void shouldThrowWhenOrderComplete() {
        Order order = Order
                .create(UUID.randomUUID(), Location.create(5, 5), Volume.create(1));
        Courier availableCourier = Courier.create(Location.create(10, 10), "Available");
        order.assign();
        order.complete();
        assertThrows(WrongStatusException.class, () -> dispatchService.dispatch(order, List.of(availableCourier)));
    }
}
