package com.elevator.service;

import com.elevator.model.Elevator;

import java.util.List;

public interface ElevatorService {
    Elevator requestElevator(int requestFloor, int destinationFloor);
    List<Elevator> getAllElevatorStatus();
    Elevator manuallyAssignElevator(Long elevatorId, int targetFloor);
    List<Elevator> simulateMovement();
}
