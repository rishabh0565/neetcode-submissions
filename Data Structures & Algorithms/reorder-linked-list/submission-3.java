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
        ListNode dummy = new ListNode(); 
        dummy.next = head; 
        ListNode slow = dummy; 
        ListNode fast = dummy; 
        while(fast!=null && fast.next!=null){
             slow = slow.next; 
             fast = fast.next.next; 
        }
        fast = slow.next; 
        slow.next = null; 
        
        ListNode prev = null; 
        while(fast!=null){
             ListNode temp = fast.next; 
             fast.next = prev ;
             prev = fast; 
             fast = temp; 
        }
        // now the head of second part is prev; 
       ListNode curr = dummy;
        while(head!=null && prev!=null){
             curr.next = head;
             head = head.next; 
             curr = curr.next; 

             curr.next = prev;  
             prev = prev.next; 
             curr = curr.next; 
        }
        if(head!=null){
             curr.next = head; 
             head = head.next; 
             curr = curr.next;
        }
        if(prev!=null){
             curr.next = prev; 
             prev = prev.next; 
             curr = curr.next;
        }
        head = dummy.next; 

        

}
}
