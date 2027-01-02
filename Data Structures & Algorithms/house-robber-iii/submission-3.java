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
    public int rob(TreeNode root) {

HashMap<TreeNode , Integer> dp = new HashMap<>();
return trav(root , dp);
    }

public int trav(TreeNode A, HashMap<TreeNode , Integer> dp){
    if(A == null) return 0;
    if(dp.containsKey(A)) return dp.get(A);

    int include = A.val;
include += A.left == null ? 0 : trav(A.left.left, dp) + trav(A.left.right , dp);
include += A.right == null ? 0 : trav(A.right.left, dp) + trav(A.right.right , dp);

int exclude = trav(A.left , dp) + trav(A.right , dp);
dp.putIfAbsent(A , Math.max(include , exclude));

return dp.get(A);

}

}