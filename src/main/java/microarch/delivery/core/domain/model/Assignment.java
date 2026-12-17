package microarch.delivery.core.domain.model;

import jakarta.persistence.*;
import libs.ddd.BaseEntity;
import libs.errs.Error;
import libs.errs.Result;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@NoArgsConstructor(force = true, access = AccessLevel.PROTECTED)
@Getter
public class Assignment extends BaseEntity<UUID> {
    private static final int MIN_DISTANCE = 1;

    private final UUID orderId;

    private final Volume volume;

    private final Location location;

    private Status status;

    private Assignment(UUID orderId, Volume volume, Location location, Status status) {
        super(UUID.randomUUID());
        this.orderId = orderId;
        this.volume = volume;
        this.location = location;
        this.status = status;
    }

    private Assignment(UUID id, UUID orderId, Volume volume, Location location, Status status) {
        super(id);
        this.orderId = orderId;
        this.volume = volume;
        this.location = location;
        this.status = status;
    }

    public static Assignment create(UUID orderId, Volume volume, Location location, Status status) {
        if (volume == null) {
            throw new IllegalArgumentException("Wrong volume of assignment");
        }
        if (location == null) {
            throw new IllegalArgumentException("Wrong location of assignment");
        }
        if (orderId == null) {
            throw new IllegalArgumentException("Wrong orderId of assignment");
        }
        if (!Status.ASSIGNED.equals(status)) {
            throw new IllegalArgumentException("Wrong status of assignment");
        }
        return new Assignment(orderId, volume, location, status);
    }

    public void complete(Location courierLocation) {
        if (courierLocation == null) {
            throw new IllegalArgumentException("Wrong courierLocation");
        }
        var distance = courierLocation.calculateDistanceTo(this.location);
        if (distance > MIN_DISTANCE) {
            throw new IllegalArgumentException("Distance to order is too big");
        }

        if (Status.COMPLETED.equals(this.status)) {
            throw new IllegalArgumentException("Wrong status!");
        }
        this.status = Status.COMPLETED;
    }

    public static Assignment restore(UUID id, UUID orderId, Volume volume, Location location, Status status) {
        return new Assignment(id, orderId, volume, location, status);
    }
}
