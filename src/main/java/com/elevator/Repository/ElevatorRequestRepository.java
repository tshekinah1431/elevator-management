package com.elevator.Repository;

import com.elevator.model.ElevatorRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElevatorRequestRepository
        extends JpaRepository<ElevatorRequest, Long> {
}
