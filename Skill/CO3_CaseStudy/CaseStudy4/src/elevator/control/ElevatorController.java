package elevator.control;

import elevator.state.ElevatorState;

public class ElevatorController {

    private ElevatorState state = ElevatorState.IDLE;
    private int currentFloor = 0;

    private ElevatorStrategy strategy;

    public void setStrategy(ElevatorStrategy strategy) {
        this.strategy = strategy;
    }

    public ElevatorState getState() {
        return state;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void moveTo(int targetFloor) {

        if (state != ElevatorState.IDLE) {
            System.out.println("Elevator is not available!");
            return;
        }

        if (strategy == null) {
            System.out.println("Movement strategy not selected!");
            return;
        }

        if (targetFloor == currentFloor) {
            System.out.println("Already on this floor.");
            return;
        }

        state = ElevatorState.MOVING;

        strategy.move(currentFloor, targetFloor);

        currentFloor = targetFloor;
        state = ElevatorState.IDLE;

        System.out.println("Elevator reached floor " + currentFloor);
    }

    public void openDoor() {

        if (state == ElevatorState.IDLE) {
            state = ElevatorState.DOOR_OPEN;
            System.out.println("Door opened.");
        } else {
            System.out.println("Cannot open door now.");
        }
    }

    public void closeDoor() {

        if (state == ElevatorState.DOOR_OPEN) {
            state = ElevatorState.IDLE;
            System.out.println("Door closed.");
        }
    }

    public void emergencyStop() {

        if (state != ElevatorState.EMERGENCY) {
            state = ElevatorState.EMERGENCY;
            System.out.println("Emergency stop activated!");
        }
    }

    public void resetEmergency() {

        if (state == ElevatorState.EMERGENCY) {
            state = ElevatorState.IDLE;
            System.out.println("Emergency reset.");
        }
    }

    public void startMaintenance() {

        if (state == ElevatorState.IDLE) {
            state = ElevatorState.MAINTENANCE;
            System.out.println("Maintenance started.");
        }
    }

    public void finishMaintenance() {

        if (state == ElevatorState.MAINTENANCE) {
            state = ElevatorState.IDLE;
            System.out.println("Maintenance completed.");
        }
    }
}