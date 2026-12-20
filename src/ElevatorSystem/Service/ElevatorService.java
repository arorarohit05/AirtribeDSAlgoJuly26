package ElevatorSystem.Service;

import ElevatorSystem.Model.Direction;
import ElevatorSystem.Model.DoorState;
import ElevatorSystem.Model.Elevator;

import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

public class ElevatorService {

    private TreeSet<Integer> upRequests;//tree set for external up requests
    private TreeSet<Integer> downRequests;//tree set for external down requests
    private TreeSet<Integer> internalRequests; // pressed internally

    ElevatorService(){
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>();
        this.internalRequests = new TreeSet<>();
    }

    public void stop(){

    }

    public void openDoor(Elevator elevator){
        elevator.setDoorState(DoorState.OPEN);
        System.out.println("Door is open at floor no "+ elevator.getCurrentFloor());
    }
    public void closeDoor(Elevator elevator){
        elevator.setDoorState(DoorState.CLOSED);
        System.out.println("Door is closed at floor no "+ elevator.getCurrentFloor());
    }

    public void displayStatus(Elevator elevator){
        System.out.println("-----");
        System.out.println("Elevator ID :"+ elevator.getId());
        System.out.println("Elevator cap :"+ elevator.getCapacity());
        System.out.println("Elevator floor :"+ elevator.getCurrentFloor());
        System.out.println("Elevator weight :"+ elevator.getCurrentWeight());
        System.out.println("Elevator direction :"+ elevator.getDirection());
        System.out.println("Elevator door :"+ elevator.getDoorState());
        System.out.println("Elevator functional :"+ elevator.isFunctional());
        System.out.println("-----");
    }

    public void externalRequest(int floorNo, Direction direction){
        if(direction == Direction.DOWN){
            downRequests.add(floorNo);
        }
        else if(direction == Direction.UP){
            upRequests.add(floorNo);
        }

        System.out.println("External Request Received from floow no " + floorNo +"to go "+ direction);
    }

    public void internalRequest(int floorNo, Elevator elevator){
        if(floorNo == elevator.getCurrentFloor()){
            System.out.println("You are already at selected floor!");
            return;
        }

        internalRequests.add(floorNo);
        System.out.println("Received internal request for floor "+ floorNo);
    }


    // every 5 secs
    public void runUntilIdle(Elevator elevator){
        while((elevator.isFunctional() && hasPendingRequests()) // lift should run
         || elevator.getDoorState() == DoorState.OPEN){ // door should get close
            step(elevator);
        }
    }


    // lift is moving and we are checking at each floor if we need to stop
    private boolean serveCurrentFloor(Elevator elevator){
        int currentFloor = elevator.getCurrentFloor();// 0th floor
        boolean shouldStop = false;

        if(internalRequests.contains(currentFloor)){
            internalRequests.remove(currentFloor);
            shouldStop = true;
            System.out.println("Intenral request required to stop at floor "+ currentFloor);
        }

        // u are already at lift floow
        if(elevator.getDirection() == Direction.IDLE){
            if(upRequests.contains(currentFloor)){
                elevator.setDirection(Direction.UP); // start moving up
            } else if(downRequests.contains(currentFloor)){
                elevator.setDirection(Direction.DOWN);
            }
        }

        if(elevator.getDirection() == Direction.UP){
            if(upRequests.contains(currentFloor)){
                upRequests.remove(currentFloor);
                shouldStop = true;
                System.out.println("External up request required to stop at floor "+ currentFloor);
            }
        }

        if(elevator.getDirection() == Direction.DOWN){
            if(downRequests.contains(currentFloor)){
                downRequests.remove(currentFloor);
                shouldStop = true;
                System.out.println("External down request required to stop at floor "+ currentFloor);
            }
        }

        if(shouldStop){
            openDoor(elevator);
        }

        return  shouldStop;
        // remove up floor while we reach there

    }


    // close the door, move the lift
    private void step(Elevator elevator){
        if(!elevator.isFunctional()){
            System.out.println("Elevetor is not working properly");
            return;
        }

        // step 1: check if door is already open
        if(elevator.getDoorState() == DoorState.OPEN){
            closeDoor(elevator);
        }

        // step 2: check pending requests
        if(!hasPendingRequests()){
            elevator.setDirection(Direction.IDLE);
            return;
        }

        // step 3: process the requests
        if(serveCurrentFloor(elevator)){
            return;
        }

        if(elevator.getDirection() == Direction.IDLE){
            chooseDirection(elevator);
        }


        // step 4: move the lift
        if(elevator.getDirection() == Direction.UP){
            if(hasRequestsUp(elevator)){
                moveUp(elevator);
                return;
            }

            elevator.setDirection(Direction.DOWN);

            if(hasRequestsDown(elevator)) {
                moveDown(elevator);
                return;
            }
        }

        // stepo 5:
        if(elevator.getDirection() == Direction.DOWN){
            if(hasRequestsDown(elevator)){
                moveDown(elevator);
                return;
            }

            elevator.setDirection(Direction.UP);

            if(hasRequestsUp(elevator)) {
                moveUp(elevator);
                return;
            }
        }


        elevator.setDirection(Direction.IDLE);

    }

    private void chooseDirection(Elevator elevator){
        if(hasRequestsUp(elevator)){
            elevator.setDirection(Direction.UP);
        }
        else if(hasRequestsDown(elevator)){
            elevator.setDirection(Direction.DOWN);
        }
        else{
            elevator.setDirection(Direction.IDLE);
        }
    }

    private void moveUp(Elevator elevator){
        elevator.setCurrentFloor(elevator.getCurrentFloor() +1);
        // hard ware
        System.out.println("Elevator is moving up to "+ elevator.getCurrentFloor());
    }

    private void moveDown(Elevator elevator){
        elevator.setCurrentFloor(elevator.getCurrentFloor() -1);
        // hard ware
        System.out.println("Elevator is moving down to "+ elevator.getCurrentFloor());
    }

    private boolean hasRequestsUp(Elevator elevator){
        int currentFloor = elevator.getCurrentFloor();
        return (upRequests.higher(currentFloor) !=null ||
                internalRequests.higher(currentFloor) !=null ||
                downRequests.higher(currentFloor) !=null);
    }

    private boolean hasRequestsDown(Elevator elevator){
        int currentFloor = elevator.getCurrentFloor();
        return (upRequests.lower(currentFloor) !=null ||
                internalRequests.lower(currentFloor) !=null ||
                downRequests.lower(currentFloor) !=null);
    }

    // currentfllor = 3
    // uprequests - > 5
    // intenral request -> 8
    // downrequest ->

    // no request = wherever lift is - keep it idle
    // if there is request - moving the lift [oth floow]

    private boolean hasPendingRequests() {
        return !upRequests.isEmpty() || !downRequests.isEmpty()
         || !internalRequests.isEmpty();
    }

    // serverParticularFloor (fllorno)
    // update current floow
    // update heap
    // update pending reqyest..

    // wather()--
    // keep looking into heaps//
}
