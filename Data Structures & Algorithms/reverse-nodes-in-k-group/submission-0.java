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
        // finding length of the linked list. 
        int length = 0;
        ListNode curr = head;  
        while(curr!=null){
             length++; 
             curr = curr.next; 
        }
        int group = length/k; 
        ListNode dummy = new ListNode(0); 
        
        // node just before group start 
        ListNode groupPrev = dummy; 
        // group first node 
        ListNode current = head; 
        while (group-- >0){
              ListNode groupTail = current;
              ListNode prev = null; 
              for(int i = 0 ; i < k ; i++){
                  ListNode temp = current.next ;
                  current.next = prev; 
                  prev = current; 
                  current = temp; 
              } 
              groupPrev.next = prev ;
              groupPrev = groupTail ;  
        }
        groupPrev.next = current; 
        return dummy.next; 
    }
}
