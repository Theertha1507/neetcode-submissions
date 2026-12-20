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
    public void reorderList(ListNode head) {
        if (head==null || head.next==null || head.next.next==null){
            return ;
        }
        // find the middle 
        // to find middle we will use slow and fast pointer
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        // now the second half 
        ListNode secondHead = slow.next;
        slow.next=null; // detaching the list frm the og list 

        // reversing the second half 
        ListNode curr = secondHead ;
        ListNode prev = null;
        while(curr!=null){
            ListNode temp = curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }

        // inserting the second list elements to the first one 
        ListNode t1= head;
        ListNode t2=prev;
        while(t2!=null){
            ListNode m1 = t1.next;
            ListNode m2=t2.next;
            t1.next=t2;
            t2.next=m1;
            t1=m1;
            t2=m2;
        }
    }
}
