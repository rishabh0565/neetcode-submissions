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
        ListNode curr = dummy; 
        // finding mid point 
        ListNode fast = head ; 
        ListNode slow = head; 
        while(fast!=null &&fast.next!=null){
             slow = slow.next;
             fast = fast.next.next; 
        }
        ListNode head2 = slow.next; 
        slow.next= null;

        ListNode prev= null; 
        ListNode current = head2; 
        while(current!=null){
             ListNode temp = current.next; 
             current.next= prev; 
             prev = current; 
             current = temp; 
        } 
        head2 = prev;

        // prev will be the new head of revesred list. 

       // now merge the 2 linked list. 

       while(head2!=null && head!=null){
           curr.next = head; 
           head = head.next; 
           curr = curr.next; 

           curr.next = head2; 
           head2 = head2.next;
           curr = curr.next;  
       } 
       if(head!=null){
         curr.next = head; 
       }
       if(head2!=null)
       curr.next = head2; 
    head = dummy.next; 
    }
}
