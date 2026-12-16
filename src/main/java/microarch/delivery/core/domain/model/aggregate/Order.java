package microarch.delivery.core.domain.model.aggregate;

import jakarta.persistence.*;
import libs.ddd.Aggregate;
import libs.errs.WrongStatusException;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.OrderStatus;
import microarch.delivery.core.domain.model.Volume;

import java.util.UUID;

@Entity
@Table(name = "order")
@NoArgsConstructor(force = true, access = AccessLevel.PROTECTED)
@Getter
public class Order extends Aggregate<UUID> {
    @Column(name = "volume")
    @Embedded
    private Volume volume;

    @Column(name = "location")
    @Embedded
    private Location location;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus status;

    private Order(UUID id, Location location, Volume volume) {
        super(id);
        this.location = location;
        this.volume = volume;
        this.status = OrderStatus.CREATED;
    }

    public static Order create(UUID orderId, Location location, Volume volume) {
        if (orderId == null)
            throw new IllegalArgumentException("Order id must not be null");
        if (location == null)
            throw new IllegalArgumentException("Order location must not be null");
        if (volume == null)
            throw new IllegalArgumentException("Order volume must not be null");
        return new Order(orderId, location, volume);
    }

    public void assign() {
        if (status != OrderStatus.CREATED) {
            throw new WrongStatusException(OrderStatus.CREATED.getName());
        }
        status = OrderStatus.ASSIGNED;
    }

    public void complete() {
        if (status != OrderStatus.ASSIGNED) {
            throw new IllegalStateException("Only ASSIGNED order can be completed");
        }
        status = OrderStatus.COMPLETED;
    }
}
