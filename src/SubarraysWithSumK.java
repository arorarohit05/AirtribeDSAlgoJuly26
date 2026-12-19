import java.util.HashMap;

public class SubarraysWithSumK {

    //   1 2 -3 1 2
    // 0 1 3  0 1 3
    public static int countSubArrays(int nums[], int k){
        HashMap<Integer,Integer> hm = new HashMap<>();
        hm.put(0,1); // 0 -> 1

        int currentSum = 0; // prefix sum till a particular index
        int count = 0;//answer

        for(int num:nums){
            currentSum = currentSum+num;
            int requiredSum = currentSum-k;
            if(hm.containsKey(requiredSum)){
                count = count + hm.get(requiredSum);
            }
            hm.put(currentSum, hm.getOrDefault(currentSum,0)+1);
        }

        return count;
    }

    static void main() {
        int nums[] = {1,2,-3,1,2};
        int k = 3;
        System.out.println(countSubArrays(nums, k));
    }
}
