package elevator.events;

public class ElevatorEvent {

    private String message;

    public ElevatorEvent(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}