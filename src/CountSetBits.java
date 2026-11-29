public class CountSetBits {

    public static int countBits(int n){

        int count = 0;
        while(n > 0){
            if((n & 1) ==1){
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    // Dynamic programming -> building our bigger input answer from smaller input answer rather than recalculating again n again

    static int[] countSetBitsEveryNum(int n){
        int ans[] = new int[n+1];

        ans[0] = 0;
        for(int i=1;i<=n;i++){
            ans[i] = ans[i>>1] + i%2;
        }

        return ans;
    }

    static void main() {
        int n = 13;
        System.out.println(countBits(n));

        int countBits[] = countSetBitsEveryNum(n);
        for(int i=0;i<=n;i++) {
            System.out.println(countBits[i]);
        }
    }
}

// N log N

//  n, array to count the set bits 0 to n
// for (o to n)


//Hint 1 -> evenry event number has last bit 0
//Hint 2 -> every off numver has last bit as 1
// 0-> 0000  -> 0
// 1-> 0001    1
//2 -> 0010    1
// 3-> 0011    2
// 4-> 0100    1
// 5-> 0101    2
//6    0110    2     6>>1  0011 -> 3 set bits still remain same
//7    0111    3     7>>1  0011 -> 3
//8    1000    1
//9            2
//             2
//             3
// 12            2
//             3


// bits[i] = bits[i/2]+0  a fix agree EVEN
// bits[i] = bits[i/2]+1

// bits[i] = bits[i/2] + (i%2)
// 100