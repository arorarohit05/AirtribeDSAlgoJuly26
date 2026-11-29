public class JumpGame {

    public static int minJumps(int nums[]){
        // total jumps needed
        int jumps = 0;

        // end of the range reachable with current jump i have taken
        int currentEnd = 0;

        // Farthest reachable so far - help to determine the range
        int farthest = 0;

        for(int i=0;i<nums.length-1;i++){
            farthest = Math.max(farthest, i+nums[i]);

            if(i == currentEnd){
                jumps++;
                currentEnd = farthest;
            }
        }
        return  jumps;
    }

    // level 0  = +1   level 1 = +1   level 2 = +1...

    // exact path

    // farthes = 2
    // currentend = 2

    static void main() {
        int arr[] = {2 ,3,1,1,4};
        System.out.println(minJumps(arr));
    }
}
