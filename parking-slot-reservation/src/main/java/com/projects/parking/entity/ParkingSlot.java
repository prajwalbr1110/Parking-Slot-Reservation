package com.projects.parking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parking_slots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String slotNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SlotStatus status;

    /**
     * slotType: CAR, BIKE, TRUCK
     */
    @Column(nullable = false)
    private String slotType;

    /**
     * @Version enables Optimistic Locking.
     * Hibernate increments this on every update.
     * If two threads read the same version and both try to update,
     * the second one gets ObjectOptimisticLockingFailureException.
     */
    @Version
    private Long version;
}
