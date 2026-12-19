package ElevatorSystem.Model;

public class Elevator {
    int id; //
    int capacity;
    int currentFloor;//25
    int currentWeight;//50
    Direction direction;
    DoorState doorState;
    boolean isFunctional;//false



    public Elevator(int id, int cap){
        this.id = id;
        this.capacity = cap;
        this.currentFloor = 0;
        this.currentWeight = 0;
        this.direction = Direction.IDLE;
        this.doorState = DoorState.CLOSED;
        this.isFunctional = true;
    }

}
