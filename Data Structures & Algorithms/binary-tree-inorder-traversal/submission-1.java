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
    public List<Integer> inorderTraversal(TreeNode root) {
     ArrayList<Integer> res = new ArrayList<>();
      trav(root , res);   
    return res;
    }

public void trav(TreeNode A, ArrayList<Integer> res){
    if(A == null) return;
    trav(A.left , res);
    res.add(A.val);
    trav(A.right , res);
}

}