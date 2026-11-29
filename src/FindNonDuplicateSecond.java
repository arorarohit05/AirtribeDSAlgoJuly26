import java.util.Scanner;

public class FindNonDuplicateSecond {

    static int singleNumberInThrice(int arr[]){
        int result = 0;

        for(int bit = 0;bit<32;bit++){
            int count = 0 ;

            // count the number of set bits in that particulart 'bit' position
            for(int num : arr){
                if((num & (1<<bit)) !=0){
                    count++;
                }
            }

            if (count % 3 != 0) {
                result = result | (1<<bit);
            }

        }


        return result;
    }

    // 2 2 2 3

    //  0041

    //     11 ->3

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(singleNumberInThrice(arr));
    }
}


// question -> int n = 2

// ans  = n +1
// ans[i] = numbers of 1's in binary represetation of that i

// int n = 2
// [ 0 1 1 2 1 5]
//   0 1 2 3 4 2

// o -------n


// x  -> 5
//     101


//   1010101010000100101
// 000000000000000000001

// while(num>0){
//  num & 1
//
// }