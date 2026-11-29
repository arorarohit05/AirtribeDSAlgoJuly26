import java.util.Arrays;

public class MinCoin {

    public static int minCoins(int[] coins, int amount){
        // 12
        // 0 ..................11
        int[] dp = new int[amount+1];
        // [0  12 1   13
        //  0  1  2   3

        // 2 5
        // amount = 3
        Arrays.fill(dp,amount+1);

        dp[0] = 0;

        // 2

        // n -> amount
        // m -> no of currencies
        // n*m

        // mlogm +

        // 1 2 5 7 9 12 15 18   -> 1000

        // n -> 10000000
        // early exist
        for(int i= 1 ;i<=amount;i++){ // i -> current amount 1 to 11
            for(int coin : coins){ // coin i am chosing
                if(coin<=i){
                    dp[i] = Math.min(dp[i] , 1 + dp[i-coin]);
                }
            }
        }

        if(dp[amount] > amount){
            return -1;
        }
        else {
            return dp[amount];
        }

    }

    static void main() {
        int coins[] = {1,2,5};
        int amount = 11;

        System.out.println(minCoins(coins,amount));


        int coins1[] = {1,2,5,7,9};
        int amount1 = 12;

        System.out.println(minCoins(coins1,amount1));

    }
}
