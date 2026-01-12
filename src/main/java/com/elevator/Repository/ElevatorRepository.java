package com.elevator.Repository;

import com.elevator.model.Elevator;
import com.elevator.model.ElevatorState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface ElevatorRepository extends JpaRepository<Elevator, Long> {

    @Query("""
        SELECT e 
        FROM Elevator e 
        WHERE e.state <> :maintenance
    """)
    List<Elevator> findOperationalElevators(
            @Param("maintenance") ElevatorState maintenance
    );
}
