package ElevatorSystem.Service;

import ElevatorSystem.Model.Direction;

// UI, buttons in the lift
public class Main {

    static void main() {
        ElevatorController elevatorController = new ElevatorController(50,0);
        elevatorController.displayStatus();

        elevatorController.externalRequest(0, Direction.DOWN);

        // passenger A
        elevatorController.externalRequest(3, Direction.DOWN); // down at 3rd floor

        elevatorController.runUntilIdle();
        // lift will reach at 3rd floor [0 to 3rd floor]

        // passenger A - select floor 8 inside
        elevatorController.internalRequest(8);

        elevatorController.runUntilIdle();

        elevatorController.displayStatus();
    }
}
