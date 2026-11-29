// str = "leetcode"
//  dp = [TFFFTFFFT]
//        01234567
//        i  j

// wordDict = ["leet", "code"]

// leet
//
//

//s = "applepenapple"
//
//wordDict = ["apple", "pen"]

// s = "catsandog"
//dp   [FFFFFFTFFT]

// and

//wordDict = ["cats", "dog", "sand", "and", "cat"]

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {

    public static boolean wordBreak(String s, List<String> worddict){
        int n = s.length();
        // "leetcode"
        //  01234567
        //  i

        Set<String> dict = new HashSet<>(worddict);// checking will be faster

        boolean[] dp = new boolean[n+1];
        dp[n] = true;//base case - empty string can always be sigmented

        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                String word = s.substring(i,j+1);

                // if my current word is present
            // and also  if rest of string also got segmented properly
                if(dict.contains(word) && dp[j+1]){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[0];
    }

    static void main() {
        String s = "catsandog";
        List<String> dict = new ArrayList<>();
        dict.add("cats");
        dict.add("dog");
        dict.add("sand");
        dict.add("and");
        dict.add("cat");
        System.out.println(wordBreak(s,dict));
    }
}
