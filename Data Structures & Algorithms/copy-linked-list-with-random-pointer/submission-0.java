/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
    Node curr = head;    
     HashMap <Node, Node> nodeMap = new HashMap<>(); 
     while(head!=null){
          Node newNode = new Node(head.val); 
          nodeMap.put(head, newNode); 
          head = head.next; 
     }

    
    for(Map.Entry<Node,Node> entry : nodeMap.entrySet()){
         Node newNode  = entry.getValue();
         Node old = entry.getKey(); 
        newNode.next = nodeMap.get(old.next); 
         newNode.random = nodeMap.get(old.random);  
    }

    return nodeMap.get(curr); 

        
    }
     
}
