public class UniquePaths {

    // only movinf right and moving down are allowed
    public static int uniquePaths(int m, int n){
        int[][] dp = new int[m][n];

        // first column
        for(int i=0;i<m;i++){
            dp[i][0] = 1;
        }

        // first row
        for(int j=0;j<n;j++){
            dp[0][j] = 1;
        }

        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }

        return dp[m-1][n-1];

    }

    static void main() {
        int m = 3;
        int n = 4;
        System.out.println(uniquePaths(m,n));
    }
}
//   0 1 2 3 - n
//0 [1,1,1,1]
//1 [1,2,3,4]
//2 [1,3,6,10]
//m

// each cell signified - sub solution
// no of paths needed to go from 0,0 to i,j
