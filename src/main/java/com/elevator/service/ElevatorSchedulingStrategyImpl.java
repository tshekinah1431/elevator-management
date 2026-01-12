package com.elevator.service;

import com.elevator.model.Elevator;
import com.elevator.model.ElevatorRequest;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Component;


@Component
public class ElevatorSchedulingStrategyImpl implements ElevatorSchedulingStrategy{
    @Override
    public Elevator selectElevator(List<Elevator> elevators, ElevatorRequest request) {
        return elevators.stream()
                .min(Comparator.comparingInt(
                        e -> Math.abs(
                                e.getCurrentFloor() - request.getRequestFloor())))
                .orElseThrow(() ->
                        new RuntimeException("No elevator available"));
    }
}
