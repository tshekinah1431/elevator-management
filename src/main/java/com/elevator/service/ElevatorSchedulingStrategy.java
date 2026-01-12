package com.elevator.service;

import com.elevator.model.Elevator;
import com.elevator.model.ElevatorRequest;

import java.util.List;

public interface ElevatorSchedulingStrategy {
    Elevator selectElevator(List<Elevator> elevators, ElevatorRequest request);
}
