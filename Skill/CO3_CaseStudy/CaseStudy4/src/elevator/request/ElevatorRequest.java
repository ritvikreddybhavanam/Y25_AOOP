package elevator.request;

public class ElevatorRequest {

    private int targetFloor;

    public ElevatorRequest(int targetFloor) {
        this.targetFloor = targetFloor;
    }

    public int getTargetFloor() {
        return targetFloor;
    }
}