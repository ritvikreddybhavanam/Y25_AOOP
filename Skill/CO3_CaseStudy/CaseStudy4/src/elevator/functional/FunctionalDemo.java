package elevator.functional;

import elevator.request.ElevatorRequest;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class FunctionalDemo {

    public static void run() {

        // Predicate: Check whether floor is valid
        Predicate<Integer> validFloor =
                floor -> floor >= 0 && floor <= 10;

        System.out.println(
                "Floor valid: " + validFloor.test(5)
        );

        // Function: Calculate estimated travel time
        Function<Integer, Integer> travelTime =
                floor -> floor * 2;

        System.out.println(
                "Estimated time: " + travelTime.apply(5) + " seconds"
        );

        // Consumer: Display notification
        Consumer<String> notification =
                message -> System.out.println("Notification: " + message);

        notification.accept("Elevator is arriving.");

        // Supplier: Create an elevator request
        Supplier<ElevatorRequest> requestSupplier =
                () -> new ElevatorRequest(5);

        ElevatorRequest request = requestSupplier.get();

        System.out.println(
                "Requested floor: " + request.getTargetFloor()
        );

        // Stream API
        List<Integer> floors =
                Arrays.asList(2, 5, 8, 12, 3);

        System.out.println("\nValid requested floors:");

        floors.stream()
                .filter(validFloor)
                .forEach(System.out::println);

        // Parallel Stream
        int total = floors.parallelStream()
                .filter(validFloor)
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Sum of valid floors: " + total);
    }
}