package microarch.delivery.adapters.out.postgres.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "courier")
public class CourierJpaEntity {

    @Id
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "location_x", nullable = false)
    private int locationX;

    @Column(name = "location_y", nullable = false)
    private int locationY;

    @Column(name = "max_volume", nullable = false)
    private double maxVolume;

    @OneToMany(mappedBy = "courier", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<AssignmentJpaEntity> assignments = new ArrayList<>();

    protected CourierJpaEntity() {
        // JPA
    }

    public CourierJpaEntity(UUID id, String name, int locationX, int locationY, double maxVolume) {
        this.id = id;
        this.name = name;
        this.locationX = locationX;
        this.locationY = locationY;
        this.maxVolume = maxVolume;
    }

    public void addAssignment(AssignmentJpaEntity assignment) {
        assignments.add(assignment);
        assignment.setCourier(this);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getLocationX() {
        return locationX;
    }

    public int getLocationY() {
        return locationY;
    }

    public double getMaxVolume() {
        return maxVolume;
    }

    public List<AssignmentJpaEntity> getAssignments() {
        return assignments;
    }
}