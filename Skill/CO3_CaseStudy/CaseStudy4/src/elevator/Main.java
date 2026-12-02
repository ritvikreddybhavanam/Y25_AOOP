package elevator;

import elevator.state.*;
import elevator.control.*;
import elevator.events.*;
import elevator.request.*;
import elevator.functional.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== SMART ELEVATOR SYSTEM =====");

        System.out.println("\n--- ELEVATOR CONTROL ---");

        ElevatorController controller = new ElevatorController();

        ElevatorStrategy strategy = (current, target) -> {

            if (target > current) {
                System.out.println("Elevator moving UP");
            } else {
                System.out.println("Elevator moving DOWN");
            }
        };

        controller.setStrategy(strategy);

        System.out.println("\n--- EVENT NOTIFICATIONS ---");

        EventManager manager = new EventManager();

        Observer passenger = event -> System.out.println("Passenger: " + event.getMessage());

        Observer security = event -> System.out.println("Security: " + event.getMessage());

        manager.subscribe(passenger);
        manager.subscribe(security);

        System.out.println("\n--- ELEVATOR REQUEST ---");

        RequestHandler floorCheck = new RequestHandler.FloorCheck();

        RequestHandler availabilityCheck = new RequestHandler.AvailabilityCheck(controller);

        floorCheck.setNext(availabilityCheck);

        ElevatorRequest request = new ElevatorRequest(5);

        ElevatorCommand command = new ElevatorCommand.RequestCommand(controller, request, floorCheck);

        command.execute();

        manager.publish(new ElevatorEvent("Elevator reached floor 5"));

        System.out.println("\n--- DOOR OPERATION ---");

        controller.openDoor();
        controller.closeDoor();

        System.out.println("\n--- EMERGENCY ---");

        controller.emergencyStop();

        manager.publish(new ElevatorEvent("Emergency stop activated!"));

        controller.resetEmergency();

        System.out.println("\n--- MAINTENANCE ---");

        controller.startMaintenance();
        controller.finishMaintenance();

        System.out.println("\n--- FUNCTIONAL PROGRAMMING ---");

        FunctionalDemo.run();

        System.out.println("\n===== SYSTEM COMPLETED =====");
    }
}