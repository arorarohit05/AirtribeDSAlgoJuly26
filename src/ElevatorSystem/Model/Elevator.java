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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public void setCurrentWeight(int currentWeight) {
        this.currentWeight = currentWeight;
    }

    public DoorState getDoorState() {
        return doorState;
    }

    public void setDoorState(DoorState doorState) {
        this.doorState = doorState;
    }

    public boolean isFunctional() {
        return isFunctional;
    }

    public void setFunctional(boolean functional) {
        isFunctional = functional;
    }
}
