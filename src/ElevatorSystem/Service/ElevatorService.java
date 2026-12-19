package ElevatorSystem.Service;

import ElevatorSystem.Model.Direction;
import ElevatorSystem.Model.Elevator;

import java.util.PriorityQueue;
import java.util.Set;

public class ElevatorService {

    private PriorityQueue<Integer> upRequests;//minheap
    private PriorityQueue<Integer> downRequests;//maxheap
    private Set<Integer> pendingRequests;

    public void externalRequest(int floorNo, Direction direction){
        //request should be added in qeueu.
        // lift should stop at particular given floor no
    }// 8,Up

    public void internalRequest(int floorNo, Elevator elevator){

        // floorno
        //
    }

    // serverParticularFloor (fllorno)
    // update current floow
    // update heap
    // update pending reqyest..

    // wather()--
    // keep looking into heaps//
}
