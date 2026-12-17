package microarch.delivery.adapters.out.postgres.model;

import jakarta.persistence.*;
import lombok.Getter;
import microarch.delivery.core.domain.model.OrderStatus;

import java.util.UUID;

@Entity
@Getter
@Table(name = "orders")
public class OrderEntity {

    @Id
    private UUID id;

    @Column(name = "location_x", nullable = false)
    private int locationX;

    @Column(name = "location_y", nullable = false)
    private int locationY;

    @Column(name = "volume", nullable = false)
    private double volume;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OrderStatus status;

    protected OrderEntity() {
        // for JPA
    }

    public OrderEntity(UUID id, int locationX, int locationY, double volume, OrderStatus status) {
        this.id = id;
        this.locationX = locationX;
        this.locationY = locationY;
        this.volume = volume;
        this.status = status;
    }
}
