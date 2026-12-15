package microarch.delivery.adapters.out.postgres.model;

import jakarta.persistence.*;
import microarch.delivery.core.domain.model.Status;

import java.util.UUID;

@Entity
@Table(name = "assignments")
public class AssignmentJpaEntity {

    @Id
    private UUID id;

    @Column(name = "order_id", nullable = false)
    private UUID orderId;

    @Column(name = "volume", nullable = false)
    private double volume;

    @Column(name = "location_x", nullable = false)
    private int locationX;

    @Column(name = "location_y", nullable = false)
    private int locationY;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "courier_id", nullable = false)
    private CourierJpaEntity courier;

    protected AssignmentJpaEntity() {
        // JPA
    }

    public AssignmentJpaEntity(UUID id, UUID orderId, double volume, int locationX, int locationY, Status status) {
        this.id = id;
        this.orderId = orderId;
        this.volume = volume;
        this.locationX = locationX;
        this.locationY = locationY;
        this.status = status;
    }

    void setCourier(CourierJpaEntity courier) {
        this.courier = courier;
    }

    public UUID getId() {
        return id;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public double getVolume() {
        return volume;
    }

    public int getLocationX() {
        return locationX;
    }

    public int getLocationY() {
        return locationY;
    }

    public Status getStatus() {
        return status;
    }
}