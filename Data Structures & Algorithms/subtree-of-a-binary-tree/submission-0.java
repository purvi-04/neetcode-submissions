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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) 
    {
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            TreeNode node=q.poll();
            if(node==null)
            continue;
            if(check(node,subRoot))
            return true;
            q.add(node.left);
            q.add(node.right);
        }
        return false;
    }
    public boolean check(TreeNode root, TreeNode subRoot)
    {
        Queue<TreeNode> pq=new LinkedList<>();
        pq.add(root);
        Queue<TreeNode> qq=new LinkedList<>();
        qq.add(subRoot);
        while(!pq.isEmpty())
        {
            TreeNode nodep=pq.poll();
            TreeNode nodeq=qq.poll();
            if(nodep==null && nodeq==null)
            continue;
            if(nodep==null && nodeq!=null)
            return false;
            if(nodep!=null && nodeq==null)
            return false;
            if(nodep.val!=nodeq.val)
            return false;
            pq.add(nodep.left);
            pq.add(nodep.right);
            qq.add(nodeq.left);
            qq.add(nodeq.right);
        }
        return true;
    }
}
