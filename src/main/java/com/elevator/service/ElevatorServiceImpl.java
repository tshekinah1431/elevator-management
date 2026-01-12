package com.elevator.service;

import com.elevator.Repository.ElevatorRepository;
import com.elevator.Repository.ElevatorRequestRepository;
import com.elevator.model.Direction;
import com.elevator.model.Elevator;
import com.elevator.model.ElevatorRequest;
import com.elevator.model.ElevatorState;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class ElevatorServiceImpl implements ElevatorService{

    @Autowired
    private ElevatorRepository elevatorRepository;

    @Autowired
    private ElevatorRequestRepository elevatorRequestRepository;

    @Autowired
    private ElevatorSchedulingStrategy schedulingStrategy;

 /*   @Override
    @CircuitBreaker(name = "elevatorService", fallbackMethod = "elevatorServiceFallback")
    public Elevator requestElevator(int requestFloor, int destinationFloor) {

        Direction direction =
                destinationFloor > requestFloor ? Direction.UP : Direction.DOWN;

        ElevatorRequest request = new ElevatorRequest();
        request.setRequestFloor(requestFloor);
        request.setDestinationFloor(destinationFloor);
        request.setDirection(direction);
        request.setRequestTime(LocalDateTime.now());

        List<Elevator> elevators =
                elevatorRepository.findOperationalElevators(ElevatorState.MAINTENANCE);

        Elevator elevator =
                schedulingStrategy.selectElevator(elevators, request);

        elevator.setState(ElevatorState.MOVING);
        elevator.setTargetFloor(requestFloor);

        request.setElevator(elevator);

        elevatorRequestRepository.save(request);
        return elevatorRepository.save(elevator);
    }*/

    @Override
    @CircuitBreaker(name = "elevatorService", fallbackMethod = "elevatorServiceFallback")
    public Elevator requestElevator(int requestFloor, int destinationFloor) {

        Direction direction =
                destinationFloor > requestFloor ? Direction.UP : Direction.DOWN;

        ElevatorRequest request = new ElevatorRequest();
        request.setRequestFloor(requestFloor);
        request.setDestinationFloor(destinationFloor);
        request.setDirection(direction);
        request.setRequestTime(LocalDateTime.now());

        // 1️⃣ Fetch all operational elevators (NOT in MAINTENANCE)
        List<Elevator> elevators =
                elevatorRepository.findOperationalElevators(ElevatorState.MAINTENANCE);

        if (elevators.isEmpty()) {
            throw new RuntimeException("No operational elevators available");
        }

        // 2️⃣ Select nearest IDLE elevator first
        Elevator selectedElevator = elevators.stream()
                .filter(e -> e.getState() == ElevatorState.IDLE)
                .min(Comparator.comparingInt(
                        e -> Math.abs(e.getCurrentFloor() - requestFloor)
                ))
                // 3️⃣ If no IDLE elevator, select nearest MOVING elevator
                .orElseGet(() ->
                        elevators.stream()
                                .min(Comparator.comparingInt(
                                        e -> Math.abs(e.getCurrentFloor() - requestFloor)
                                ))
                                .orElseThrow(() ->
                                        new RuntimeException("No elevators available"))
                );

        // 4️⃣ Assign elevator
        selectedElevator.setState(ElevatorState.MOVING);
        selectedElevator.setTargetFloor(requestFloor);
        selectedElevator.setDirection(direction);

        request.setElevator(selectedElevator);

        elevatorRequestRepository.save(request);
        return elevatorRepository.save(selectedElevator);
    }


    @Override
    @Transactional(readOnly = true)
    public List<Elevator> getAllElevatorStatus() {
        return elevatorRepository.findAll();
    }

    @Override
    public Elevator manuallyAssignElevator(Long elevatorId, int targetFloor) {

        Elevator elevator = elevatorRepository.findById(elevatorId)
                .orElseThrow(() ->
                        new RuntimeException("Elevator not found with id: " + elevatorId)
                );

        elevator.setTargetFloor(targetFloor);

        // Set direction
        if (targetFloor > elevator.getCurrentFloor()) {
            elevator.setDirection(Direction.UP);
        } else if (targetFloor < elevator.getCurrentFloor()) {
            elevator.setDirection(Direction.DOWN);
        } else {
            elevator.setDirection(Direction.NONE);
        }

        elevator.setState(ElevatorState.MOVING);

        return elevatorRepository.save(elevator);
    }


    public Elevator elevatorServiceFallback(int requestFloor, int destinationFloor, Throwable ex) {
        throw new RuntimeException("Elevator service unavailable");
    }
}
