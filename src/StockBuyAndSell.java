public class StockBuyAndSell {


    // dp[day][can buy]

    // n*2
    public static int maxProfit(int[] prices){

        Integer[][] memo = new Integer[prices.length][2];
        return solve(prices,0,1,memo);
    }
        //  0-> cant buy 1->can buy
    //0
    //1
    //2
    //3
    //4

    // 5
    //canBuy - state of recursion
    public static int solve(int[] prices,int day, int canBuy,Integer[][] memo){
        // base case to stop
        if(day >= prices.length){
            return 0;
        }

        if(memo[day][canBuy] != null){
            return memo[day][canBuy]; // reuse it
        }

        int profit;

        if(canBuy == 1){
            //choice 1 : buy the stock today
            int buy = -prices[day] + solve(prices,day+1,0,memo); // u cant buy

            // choice 2: do not buy skip
            int skip = solve(prices,day+1,1,memo);//u can buy

            profit =  Math.max(buy,skip);
        }
        else{
            //choice 1: sell + cooldown
            int sell = prices[day] + solve(prices,day+2,1,memo);

            //choice 2: hold
            int hold = solve(prices,day+1,0,memo);

            profit = Math.max(sell,hold);
        }

        memo[day][canBuy] = profit; // already solved
        return profit;
    }

    // day , can buy ->

    // solve(0,1)
    //   -> -1 + solve(1,0);
                //  2+solve(3,1)
                // solve(2,0)

    //   -> solve(1,true);
              // -2 + solve(2,0)
              // solve(2,true)- i will not solve



    //1 2
    //2,3

    static void main() {
        int[] prices = {1,2,3,0,2};
        //      1->2. = 1
        //      0->2.  = 2 - 3
        System.out.println(maxProfit(prices));
    }
}
