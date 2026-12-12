public class UniquePathsII {

    public static int noOfPaths(int[][] obstaclesGrid){
        int m = obstaclesGrid.length;
        int n = obstaclesGrid[0].length;

        // corner case
        if(obstaclesGrid[0][0] == 1 || obstaclesGrid[m-1][n-1] ==1){
            return 0;// no path to reach
        }

        int[][]dp = new int[m][n];

        dp[0][0] = 1;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(obstaclesGrid[i][j] == 1){
                    dp[i][j] = 0;
                    continue;
                }

                // we will calculate
                if(i==0 && j==0){
                    continue;
                }

                int up = 0;
                if(i>0){
                    up = dp[i-1][j];
                }

                int left = 0;
                if(j>0){
                    left = dp[i][j-1];
                }

                dp[i][j] = up+left;

            }
        }

        return dp[m-1][n-1];
    }


    public static int noOfPathsSpaceOptimized(int[][] obstaclesGrid){
        int m = obstaclesGrid.length;
        int n = obstaclesGrid[0].length;

        // corner case
        if(obstaclesGrid[0][0] == 1 || obstaclesGrid[m-1][n-1] ==1){
            return 0;// no path to reach
        }

        int[] dp = new int[n];

        dp[0] = 1;

        for(int i=0;i<m;i++) {
            for (int j = 0; j < n; j++) {
                if (obstaclesGrid[i][j] == 1) {
                    dp[j] = 0;
                }
                else if(j>0){
                    dp[j] = dp[j]+dp[j-1];
                }
            }
        }

        return dp[n-1];
    }
    static void main() {
        int grid[][] = { {0,0,1},
                         {0,0,0},
                         {0,0,0}};

        System.out.println(noOfPaths(grid));
        System.out.println(noOfPathsSpaceOptimized(grid));
    }

}

// [1,1,2]
