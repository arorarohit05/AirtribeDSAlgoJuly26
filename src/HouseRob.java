public class HouseRob {

    // n = 5
     //0 1   2  3  4
    //{200,7,9,30,1};

    // p2 = 200 | p1 = 200
    //
    // recursion
    // memoization
    // tabulation
    // space optimization


    // bottom up DP
    public static  int rob(int[] nums){
        int n = nums.length;
        if(n==1){
            return nums[0];
        }
        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);

        for(int i=2;i<n;i++){
            int curr = Math.max(prev1 , prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    static void main() {
        int nums[] = {200,7,9,30,1};
        System.out.println(rob(nums));
    }

}
