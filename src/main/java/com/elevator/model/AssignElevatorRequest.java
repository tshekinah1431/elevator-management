package com.elevator.model;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AssignElevatorRequest {

    @NotNull
    @Min(0)
    private Integer targetFloor;

    public Integer getTargetFloor() {
        return targetFloor;
    }
}
