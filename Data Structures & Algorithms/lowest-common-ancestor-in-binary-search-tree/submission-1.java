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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) 
    {
        TreeNode common=root;
        TreeNode route=root;
        while(true)
        {
            common=route;
            if(p==route || q==route)
            {
                break;
            }
            else if(p.val<route.val && q.val<route.val)
            {
                route=route.left;

            }
            else if(p.val>route.val && q.val>route.val)
            {
                route=route.right;
            }
            else
            {
                break;
            }
        }
        return common;
    }
}
