package ElevatorSystem.Service;

import ElevatorSystem.Model.Direction;
import ElevatorSystem.Model.Elevator;

public class ElevatorController {

    Elevator elevator;
    int maxFloor;
    int minFloor;
    ElevatorService elevatorService;

    ElevatorController(int floors, int minFloor){
        this.minFloor = minFloor;
        this.maxFloor = floors;
        this.elevator = new Elevator(1,1000);
        this.elevatorService = new ElevatorService();
    }

    public void stop(){
        elevatorService.stop();
    }

    public void openDoor(){
        elevatorService.openDoor(elevator);
    }

    public void closeDoor(){
        elevatorService.closeDoor(elevator);

    }

    // try catch..
    // UTs

    public void externalRequest(int floorNo, Direction direction){

        // ratelimiting
        // authz


        if(floorNo > maxFloor || floorNo<minFloor){
            System.out.println("Request invalidated! Invalid Floor");
            return;
        }

        if(direction == null || direction ==Direction.IDLE){
            System.out.println("Request invalidated! Invalid Direction");
            return;
        }

        if(floorNo == minFloor && direction == Direction.DOWN){
            System.out.println("Cant got down from "+ minFloor +"floor");
            return;
        }

        if(floorNo == maxFloor && direction == Direction.UP){
            System.out.println("Cant got up from "+ minFloor +"floor");
            return;
        }

        if(!elevator.isFunctional()){
            System.out.println("Elevator not working");
            return;
        }

// forwarding the request to the service layer
        this.elevatorService.externalRequest(floorNo,direction);

        //request should be added in qeueu.
        // lift should stop at particular given floor no
    }// 8,Up

    public void internalRequest(int floorNo){
        if(floorNo > maxFloor || floorNo<minFloor){
            System.out.println("Request invalidated! Invalid floor");
            return;
        }

        if(!elevator.isFunctional()){
            System.out.println("Elevator not working");
            return;
        }

        this.elevatorService.internalRequest(floorNo,elevator);
        // lift should take u to that floor
    }


    public void displayStatus(){
        this.elevatorService.displayStatus(elevator);
    }

    //
    public void runUntilIdle(){
        this.elevatorService.runUntilIdle(elevator);
    }


}
