package com.elevator.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "elevator_requests")
@Schema(description = "Represents an elevator request in the system")
public class ElevatorRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique request ID", example = "1")
    private Long id;

    @Schema(description = "Request floor", example = "3")
    private int requestFloor;

    @Schema(description = "Destination floor", example = "8")
    private int destinationFloor;

    @Schema(description = "Direction of the elevator")
    @Enumerated(EnumType.STRING)
    private Direction direction; // UP, DOWN

    @Schema(description = "Request time")
    private LocalDateTime requestTime;

    @Schema(description = "Elevator assigned to the request")
    @ManyToOne/*(targetEntity = Elevator.class, fetch = FetchType.EAGER)*/
   /* @JoinColumn(name = "elevator_id")*/
    private Elevator elevator;
}


