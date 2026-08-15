/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public boolean hasCycle(ListNode head) 
    {
        ListNode fast=head.next;
        if(head.next==null || head.next.next==null)
        return false;
        ListNode slow=head.next.next;
        while(fast!=null && slow!=null)
        {
            
            if(fast==slow)
            {
                return true;
            }
            fast=fast.next;
            slow=slow.next.next;
        }
        return false;
    }
}
