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
    public ListNode reverseKGroup(ListNode head, int k) {
          ListNode curr = head; 
          int sizeLL = 0 ; 
          while(curr!=null){
             sizeLL++; 
             curr = curr.next; 
          }
         int group = sizeLL/k; 
         ListNode dummy = new ListNode(0); 
         ListNode current = dummy; 
         curr = head; 
         ListNode prev = null; 
         while(group-- >0){
            ListNode tail = curr; 
            for(int i = 0; i<k ; i++){
                 ListNode temp  = curr.next ; 
                 curr.next = prev; 
                 prev = curr; 
                 curr = temp;
            }
           current.next = prev; 
           current = tail; 
         }
         current.next = curr; 
         return dummy.next; 

    }
}
