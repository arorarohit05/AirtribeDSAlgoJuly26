import java.util.Arrays;

public class MinCostToBuildTree {


    // 6 2 4 5

    //   0   1   2  3
    //0  0  -1  -1 -1
    //1 -1   0  -1 -1
    //2 -1  -1   0  -1
    //3 -1  -1   -1. 0
    public static int minCost(int arr[]){
        int n = arr.length;
        int[][] maxLeaf = new int[n][n];
        for(int i=0;i<n;i++){
            maxLeaf[i][i] = arr[i];
            for(int j=i+1;j<n;j++){
                maxLeaf[i][j] = Math.max(maxLeaf[i][j-1],arr[j]);
            }
        }

        int[][] memo = new int[n][n];
        for(int[] row:memo)
        {
            Arrays.fill(row,-1);
        }
        return solve(arr,maxLeaf,memo,0,arr.length-1);
    }

    // memo[left][right] -> min cpst required to built tree using element from left to right

    // recursion + memorization
    public static int solve(int arr[],int maxLeaf[][],int[][] memo, int left, int right){
        // base case : only 1 node left : leaf node
        if(left == right){
            memo[left][left] = 0;
            return 0;
        }

        if(memo[left][right] !=-1){
            return memo[left][right];//avoiding resolving the sub solution
        }

        int minCost = Integer.MAX_VALUE;

        // 0  1 2 |  3
        // l.    r

        // leftcost +rightcost + cost of this root
        // Try for every possible split
        for(int k=left;k<right;k++){
            //min cost of left subtree
            int leftCost = solve(arr,maxLeaf,memo,left,k);
            // min cost of right subtree
            int rightCost = solve(arr,maxLeaf,memo,k+1,right);

            // root cost
            int leftMax = maxLeaf[left][k];//findMax(arr,left,k);
            int rightMax = maxLeaf[k+1][right];//findMax(arr,k+1,right);
            int rootCost = leftMax*rightMax;

            // current split
            int totalCost = leftCost + rightCost + rootCost;
            minCost = Math.min(minCost,totalCost);
        }
        memo[left][right] = minCost;
        return minCost;
    }
    // 0 1 2 3
    // 6 2 4 5 - keep the max from i to j stored somewhere

    //. 0 1 2 3
    //0 6 6 6 6
    //1.- 2 4 5
    //2 - - 4 5
    //3 - - - 5

//    public static int findMax(int arr[],int left, int right){
//        int max = arr[left];
//        for(int i=left+1;i<=right;i++){
//            max = Math.max(max,arr[i]);
//        }
//        return max;
//    }

    static void main() {
        int arr[] = {6,2,4,5};
        System.out.println(minCost(arr));
    }
}
// 0 1 2 3
// 6 2 4 5


//       solve(arr,0,3)
// k=0                k=1              k=2
//[6][2 4 5]          [6,2][4,5]       [6,2,4][5]
// solve[0,0]->0     solve[0,1]       solve[0,2]
// solve[1,3]->28       solve[2,3]       solve[3,3]
// 58                   minb               minc

// 1 2 3
// 2 4 5
// k=1           k=2
//2 [45]           [24] 5
//0+20+10       8+0+20
// 30            28


//.  30
// 6    20
//     8   5
//    2 4
