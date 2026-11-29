public class ZeroOneKnapSack {

    public static int knapsack(int[] weights, int[] values, int cap){
        int n = weights.length;

        int[][]dp = new int[n+1][cap+1];

        for(int i=1;i<=n;i++){
            int weight = weights[i-1];
            int value = values[i-1];

            for(int w=1;w<=cap;w++){
                // case 1: dont take current item
                dp[i][w] = dp[i-1][w]; // copied the above clear -

                // case 2: is the weight manaegable
                // only then you will conside the case to take it
                if(weight<=w){// can i take it
                    dp[i][w] = Math.max(dp[i][w] , value + dp[i-1][w-weight]);
                }
            }
        }
        return dp[n][cap];
    }

    static void main() {
        int[] weights = {1,3,4,5};
        int[] values =  {1,4,5,7};
        int cap = 7;
        System.out.println(knapsack(weights,values,cap));
     }
}
