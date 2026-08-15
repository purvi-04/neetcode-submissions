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
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        ListNode dummy=new ListNode(0,head);
        ListNode curr=head;

        for(int i=1;i<=n;i++)
        {
            curr=curr.next;
        }
        ListNode x=dummy;
        while(curr!=null)
        {
            curr=curr.next;
            x=x.next;
        }
        x.next=x.next.next;
        return dummy.next;
    }
}
