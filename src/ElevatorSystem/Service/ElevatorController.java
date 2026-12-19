package ElevatorSystem.Service;

import ElevatorSystem.Model.Direction;
import ElevatorSystem.Model.Elevator;

public class ElevatorController {

    Elevator elevator;
    int maxFloor;
    ElevatorService elevatorService;

    ElevatorController(int floors){
        this.maxFloor = floors;
        this.elevator = new Elevator(1,1000);
        this.elevatorService = new ElevatorService();
    }

    public void stop(){

    }

    public void openDoor(){

    }

    public void closeDoor(){

    }

    public void externalRequest(int floorNo, Direction direction){
        if(floorNo > maxFloor){
            System.out.println("Request invalidated!");
            return;
        }

        //
        //
        this.elevatorService.externalRequest(floorNo,direction);



        //request should be added in qeueu.
        // lift should stop at particular given floor no
    }// 8,Up

    public void internalRequest(int floorNo){
        if(floorNo > maxFloor){
            System.out.println("Request invalidated!");
            return;
        }

        this.elevatorService.internalRequest(floorNo,elevator);
        // lift should take u to that floor
    }


}
