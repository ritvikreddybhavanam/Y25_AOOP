package elevator.request;

import elevator.control.ElevatorController;
import elevator.state.ElevatorState;

public abstract class RequestHandler {

    protected RequestHandler next;

    public void setNext(RequestHandler next) {
        this.next = next;
    }

    public abstract boolean check(ElevatorRequest request);

    public boolean handle(ElevatorRequest request) {

        if (!check(request)) {
            return false;
        }

        if (next != null) {
            return next.handle(request);
        }

        return true;
    }

    // Check whether requested floor is valid
    public static class FloorCheck extends RequestHandler {

        public boolean check(ElevatorRequest request) {

            if (request.getTargetFloor() < 0 ||
                    request.getTargetFloor() > 10) {

                System.out.println("Invalid floor!");
                return false;
            }

            System.out.println("Floor check passed.");
            return true;
        }
    }

    // Check whether elevator is available
    public static class AvailabilityCheck extends RequestHandler {

        private ElevatorController controller;

        public AvailabilityCheck(ElevatorController controller) {
            this.controller = controller;
        }

        public boolean check(ElevatorRequest request) {

            if (controller.getState() != ElevatorState.IDLE) {
                System.out.println("Elevator is unavailable!");
                return false;
            }

            System.out.println("Availability check passed.");
            return true;
        }
    }
}