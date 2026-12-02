package elevator.request;

import elevator.control.ElevatorController;

public interface ElevatorCommand {

    void execute();

    class RequestCommand implements ElevatorCommand {

        private ElevatorController controller;
        private ElevatorRequest request;
        private RequestHandler handler;

        public RequestCommand(
                ElevatorController controller,
                ElevatorRequest request,
                RequestHandler handler) {

            this.controller = controller;
            this.request = request;
            this.handler = handler;
        }

        @Override
        public void execute() {

            if (handler.handle(request)) {
                controller.moveTo(request.getTargetFloor());
            } else {
                System.out.println("Elevator request rejected.");
            }
        }
    }
}