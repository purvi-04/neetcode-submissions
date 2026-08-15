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
        TreeNode proute=root;
        TreeNode qroute=root;
        while(true)
        {
            if(proute==qroute)
            {
                common=proute;
            }
            if(p.val==proute.val || q.val==qroute.val)
            break;
            if(p.val>proute.val)
            proute=proute.right;
            else 
            proute=proute.left;
            if(q.val>qroute.val)
            qroute=qroute.right;
            else
            qroute=qroute.left;
        }
        return common;
    }
}
