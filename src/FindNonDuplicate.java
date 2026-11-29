import java.util.Scanner;

public class FindNonDuplicate {

   static int singleNumber(int arr[]){
        int ans = 0;

        for(int i:arr){
            ans = ans ^ i;
        }

        return ans;
    }
    // a^(b^c) = (a^b)^c
    //2 5 8 3 6 9 13 2 5 8 3 6 13


    // every element was twice except 1
    // every element is thrice except 1 ????

    // 2 2 3 3 5 2 3


    // 2 2 2 3
    // XOR
    // 0 2^3 -> 1
    //  010
    //  011
    //   001

//
    //  2 ->    0010
    // 2->      0010
    // 3->      0011
    // 2->      0010
    //          0041
    //          0011

    //         abcmn -> at every position


    // every number which is thrice -> all its set bits will occur in multiples of 3 ???

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(singleNumber(arr));
    }
}

// every nuber was trice except one -> XOR
// every number is thrice expect one-> ?????
