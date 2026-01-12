package com.elevator.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


@Entity
@Table(name = "elevators")
@Schema(description = "Represents an elevator in the system")
public class Elevator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique elevator ID", example = "1")
    private Long id;

    @Schema(description = "Current floor of the elevator", example = "3")
    private int currentFloor;

    @Schema(description = "Target floor of the elevator", example = "8")
    private int targetFloor;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Current state of the elevator")
    private ElevatorState state; // MOVING, IDLE, MAINTENANCE

    @Enumerated(EnumType.STRING)
    @Schema(description = "Movement direction")
    private Direction direction; // UP, DOWN, NONE

    @Schema(description = "Capacity of the elevator", example = "10")
    private int capacity;

    @Schema(description = "Last maintenance date and time")
    private LocalDateTime lastMaintenance;

    @Schema(description = "List of elevator requests")
    @OneToMany(mappedBy = "elevator", cascade = CascadeType.ALL)
    private List<ElevatorRequest> requests;
}