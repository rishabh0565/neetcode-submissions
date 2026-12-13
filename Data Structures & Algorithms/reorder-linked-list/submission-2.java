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
         ListNode dummy = new ListNode(0); 
         ListNode slow = dummy ; 
         ListNode fast = dummy; 
         dummy.next = head; 
         while(fast!=null && fast.next!=null){
             fast = fast.next.next; 
             slow = slow.next; 
         }
         ListNode prev = null;  
         ListNode current = slow.next;
         slow.next = null; 
         while(current!=null){
             ListNode temp = current.next; 
             current.next = prev ; 
             prev = current; 
             current = temp; 
         }
        ListNode first = head;
        ListNode second = prev;
        while (second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }
}
