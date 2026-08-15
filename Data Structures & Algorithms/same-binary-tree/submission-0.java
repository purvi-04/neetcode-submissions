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
    public boolean isSameTree(TreeNode p, TreeNode q) 
    {
        Queue<TreeNode> pq=new LinkedList<>();
        Queue<TreeNode> qq=new LinkedList<>();
        pq.add(p);
        qq.add(q);
        while(!pq.isEmpty())
        {
            TreeNode pnode= pq.poll();
            TreeNode qnode= qq.poll();
            if(pnode==null && qnode==null)
            continue;
            if(pnode!=null && qnode==null)
            return false;
            if(pnode==null && qnode!=null)
            return false;
            if(pnode.val!=qnode.val)
            return false;
            pq.add(pnode.left);
            pq.add(pnode.right);
            qq.add(qnode.left);
            qq.add(qnode.right);
        }
        return true;
    }
}
