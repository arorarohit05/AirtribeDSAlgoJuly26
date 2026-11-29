import java.util.Arrays;

public class Fibonacci {

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // each state is calculated only once
    // memoization - top down dp approach
    public static int fibonacciMemo(int n, int[] dp) {

        if(dp[n] !=-1){ // solved earlier already
            return dp[n];
        }

        dp[n] =  fibonacciMemo(n - 1,dp) + fibonacciMemo(n - 2,dp);
        return dp[n];
    }

    // Tabulation // bottom up approach - start from smallest known answers and build upwards

    public static int fibonacciTab(int n){
        if(n<=1){
            return n;
        }

        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }

    // space optimization ---
    // dp[i] = dp[i-1] + dp[i-2]
    // we only need previous 2 answers

    public static int fibonacciTabSO(int n){
        if(n<=1){
            return n;
        }

        int prev2 = 0;
        int prev1 = 1;

        for(int i=2;i<=n;i++){
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }


    // 0   1    1   2
    //         p2    p1

    // [ 0 1,  1]

    //    fib(5)
    //  4          3
    //3   2
 // 2  1
 //1  0

    static void main() {
        int n = 8;
        System.out.println(fibonacci(n));

        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        dp[0] = 0;
        dp[1]=1;
        System.out.println(fibonacciMemo(n, dp));

        System.out.println(fibonacciTab(n));

        System.out.println(fibonacciTabSO(n));
    }
}


// 0 1 1 2 3 5 8
// 0 1 2 3 4 5 6th


//  5 questions - before writing algo

// state -> dp[]
// dp[i] signifies
