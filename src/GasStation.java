/*

N gas stations arranged in circular route

gas[] - amount of gas available at that station
cost[] - amount of gas required to travel from i to (i+1)%n
//       0 1 2 3 4
gas[] = [1,2,3,4,5]
cost[]= [3,4,5,1,2]

answer = 3 , 3rd indexx
gas = 3
cost = 5
remianing = 0

output = position

// Index = 3 = gas station index 3
Gas = 4 = gas available at index 3
Cost = 1 = amount of gas required from index 3 to 4

// remaining = 3

// index = 4
gas = 5
cost = 2
remianing = 6

Gastask = fill [0]
// u can start from anywhere
// find that index from where u should start - and u should be able to cover whole circle


// 0 1 2 3 4 0

        0  1  2
gas  = [2, 3, 4]
cost = [3, 4, 3]

-1

*/
public class GasStation {


    public static int startingPoint(int[] gas, int cost[]){
        int totalGas = 0;
        int currentTank = 0;

        int start = 0;

        for(int i=0;i<gas.length;i++){
            int netGas = gas[i]-cost[i];

            // across all station
            totalGas+= netGas;

            // gas from start point
            currentTank+= netGas;

            if(currentTank<0){
                start = i+1;// why???
                currentTank = 0;
            }
         }

        // 0 1 2
        //g4 3
        //c3 5

        // statrt =6
        // i = 5

        if(totalGas<0){
            return -1;
        }


        return start;
    }
    //      s      ->
    //g {3, 3, 3, 4, 6};
    //c {2, 2, 7, 1, 2};
    //start = 3
    // -2
    static void main() {


        int gas[] = {1, 2, 3, 4, 6};
        int cost[] = {3, 4, 5, 1, 2};
        System.out.println(startingPoint(gas, cost));
    }

}



/*               s
        0  1  2  3  4
gas  = [1, 2, 3, 4, 6]
cost = [3, 4, 5, 1, 2]
Net  = [-2,-2,-2,3,4]

totalgas = 1
currenttank = 7 , when we started from start , this is hjow much i am left with
start = 3


// minimu cost

 */

// i