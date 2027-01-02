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
    public TreeNode removeLeafNodes(TreeNode root, int target) {
trav(root.left , target , "left" , root);   
trav(root.right , target , "right" , root);
if(root.val == target && root.left == null && root.right == null) return null;

return root;
    }

public void trav(TreeNode A, int target , String side , TreeNode parent){
if(A == null) return;


trav(A.left , target , "left" , A);
trav(A.right , target , "right" , A);

if(A.val == target && A.left == null && A.right == null){
    if(side.equals("left")) parent.left = null;
    else parent.right = null;
    return;
}

}

}