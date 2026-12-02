package elevator.control;

public interface ElevatorStrategy {
    void move(int currentFloor, int targetFloor);
}