public class EditDistance {

    //    "  c   a            t
    // "0  0  1   2           3
    // c1 1   0    x
    // u2 2      3 options
    // t3 3

    public static int minDistance(String word1, String word2){
        int m = word1.length();
        int n = word2.length();


        int dp[][] = new int[m+1][n+1];

        for(int i = 0 ; i<=m;i++){
            dp[i][0] = i;
        }

        for(int i = 0 ; i<=n;i++){
            dp[0][i] = i;
        }

        for(int i=1;i<=m;i++){ // 1 -> 2 - >3
            for(int j=1;j<=n;j++){
                char c1 = word1.charAt(i-1);
                char c2 = word2.charAt(j-1);

                if(c1 == c2){
                    dp[i][j] = dp[i-1][j-1];
                }
                else{
                    dp[i][j] = 1 + Math.min(dp[i-1][j-1], Math.min(dp[i][j-1],dp[i-1][j]));
                }
            }
        }
        return dp[m][n];

    }

    static void main() {
        String s1 = "catys";
        String s2 = "cat";

        System.out.println(minDistance(s1,s2));
    }
}
