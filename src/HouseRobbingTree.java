public class HouseRobbingTree {

    class TreeNode{
        int data;
        TreeNode left;
        TreeNode right;
    }

    public static int rob(TreeNode root){
        int[] result = dfs(root);// [skip root, taking root]
        return Math.max(result[0],result[1]);
    }

    // L R N

    //            1[1+s1+s2 , max()]
    // 3[s1,t1]         5[s2,t2]



    //       1
    //    9     2
    // 3[0,3]       8[0,8]  7[0,7]
//  [0,0][0,0]
    // a new node
    public static int[] dfs(TreeNode node){
        if(node == null){
            return new int[]{0,0};
        }

        int[] left = dfs(node.left); // [0-> skip , 1 -> take]
        int[] right = dfs(node.right); // storing the answer for left and right nor and then bulding above ->? DP

        int robCurrent = node.data + left[0] + right[0];
        int skipCurrent = Math.max(left[0]+right[1],Math.max(left[1]+right[0],left[1]+right[1]));
        return new int[]{skipCurrent,robCurrent};
    }

    static void main() {

    }
}
