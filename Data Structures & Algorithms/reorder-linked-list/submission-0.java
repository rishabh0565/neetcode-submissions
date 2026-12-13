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
             ListNode slow = head; 
          ListNode fast = head.next; 
         while(fast!=null&&fast.next!=null){
           
           slow = slow.next; 
           fast = fast.next.next; 
         }
         
         /// now reverse part 2 
        ListNode prev = null; 
        ListNode second = slow.next; 
        slow.next = null; 
         while(second!=null){
              ListNode temp = second.next; 
              second.next = prev; 
              prev = second ; 
              second = temp; 
         }
         
         second = prev;
         ListNode first = head; 
           

         // now merge both the part linked list
         while(second!=null){
        	 ListNode temp1 = first.next; 
        	 ListNode temp2 = second.next; 
             first.next = second;
             second.next = temp1 ; 
             first = temp1;
             second = temp2;   
         }
        
    } 
}
