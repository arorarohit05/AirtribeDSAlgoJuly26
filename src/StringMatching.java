public class StringMatching {

    public static int indexIfPresent(String str1, String str2){
        int n = str1.length();//11
        int m = str2.length();//5

        if(m == 0){
            return -1;
        }

        if(m>n){
            return -1;
        }

        for(int i=0;i<=n-m;i++){
            int j=0;
            while(j<m && str1.charAt(i+j) == str2.charAt(j)){
                j++;
            }
            if(j==m){
                return i;
            }
        }
        return -1;
    }

    static void main() {
        String str1 = "mississippi";
        //             0123456
        String str2 = "issip";// 5

        System.out.println(indexIfPresent(str1,str2));
    }
}
