-- Insert Elevator
INSERT INTO elevators (
    current_floor,
    target_floor,
    state,
    direction,
    capacity,
    last_maintenance
) VALUES (
    0,
    5,
    'IDLE',
    'NONE',
    10,
    CURRENT_TIMESTAMP
);

-- Insert Elevator Request
INSERT INTO elevator_requests (
    request_floor,
    destination_floor,
    direction,
    request_time,
    elevator_id
) VALUES (
    2,
    8,
    'UP',
    CURRENT_TIMESTAMP,
    1
);