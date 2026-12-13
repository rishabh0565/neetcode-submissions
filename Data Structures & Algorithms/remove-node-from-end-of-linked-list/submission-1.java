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
   	public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode prev = null; 
        ListNode current = head; 
        while(current!=null){
            ListNode temp = current.next; 
            current.next = prev; 
            prev = current; 
            current = temp; 
        }
        
        current  = prev; 
        if(n==1) {
        	 prev = prev.next; 
        }
        else { 
        	int count = 1; 
        	while(count<n-1 && current!=null) {
        		 count++; 
        		 current = current.next; 
        	}
        	if(current!=null && current.next!=null) {
        		 current.next = current.next.next; 
        	}
        }
        head = prev; 
         prev = null; 
        current = head ; 
        while(current!=null){
            ListNode temp = current.next; 
            current.next = prev; 
            prev = current; 
            current = temp; 
        }

        return prev; 

   }
}
