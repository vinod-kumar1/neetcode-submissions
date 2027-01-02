/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxPathSum(TreeNode root) {
if(root == null) return 0;

     int res[] = new int[] {root.val};   

trav(root , res);

return res[0];
    }

public int trav(TreeNode A, int[] res){
    if(A == null) return 0;

    int left = trav(A.left , res);
    int right = trav(A.right , res);
    int temp = A.val;

temp = Math.max(temp , A.val + left);
temp = Math.max(temp , A.val + right);

res[0] = Math.max(res[0] , Math.max(temp , A.val + left + right));

return temp > 0 ? temp : 0;
}

}

// The key takeaway: You calculate the two-sided subtree path locally, update the global answer, and return only the one-sided extendable path to the parent.