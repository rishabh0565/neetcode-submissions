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
     
        ListNode temp = head;
        int length = 0 ; 
        while(temp!=null){
           length++; 
        temp  =  temp.next; 
        } 
       temp = head; 
        int group = length/k; 
        ListNode dummy = new ListNode(0); 
        // node just before the group start 
        ListNode groupPrev = dummy;
        // node at start of group 
        ListNode current = head; 
        while(group-->0){
            ListNode prev = null; 
            ListNode groupTail = current; 
          for(int i = 0 ; i<k ; i++){
              ListNode t = current.next; 
              current.next = prev; 
              prev = current; 
              current = t; 
          }
          groupPrev.next = prev; 
          groupPrev = groupTail; 
        }
        groupPrev.next = current; 
        return dummy.next; 
    }
}
