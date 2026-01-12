package com.elevator.controller;

import com.elevator.model.AssignElevatorRequest;
import com.elevator.model.Elevator;
import com.elevator.model.ElevatorRequest;
import com.elevator.service.ElevatorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elevators")
@RequiredArgsConstructor
@Tag(name = "Elevator API", description = "Endpoints for elevator operations")
public class ElevatorController {

    @Autowired
    private  ElevatorService elevatorService;

    @Operation(
            summary = "Request an elevator",
            description = "Assigns the best available elevator based on scheduling strategy"
    )
    @PostMapping("/request")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Elevator assigned successfully")

    })
    public ResponseEntity<Elevator> requestElevator(
            @RequestParam int requestFloor,
            @RequestParam int destinationFloor) {

        Elevator elevator = elevatorService.requestElevator(requestFloor, destinationFloor);
       return ResponseEntity.ok(elevator);
        //return ResponseEntity.status(HttpStatus.CREATED).body(elevator);

    }


    @GetMapping("/status")
    @Operation(summary = "Get status of all elevators")
    public ResponseEntity<List<Elevator>> getAllElevatorStatus() {
        return ResponseEntity.ok(elevatorService.getAllElevatorStatus());
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<Elevator> assignElevator(
            @PathVariable Long id,
            @Valid @RequestBody AssignElevatorRequest request) {

        Elevator elevator =
                elevatorService.manuallyAssignElevator(id, request.getTargetFloor());

        return ResponseEntity.ok(elevator);
    }

    @PostMapping("/simulate")
    public ResponseEntity<List<Elevator>> simulateMovement() {
        return ResponseEntity.ok(elevatorService.simulateMovement());
    }
}