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
        HashMap<Node, Node> map = new HashMap<>(); 
        Node curr = head; 
        while(head!=null){
            Node node = new Node(head.val);
            map.put(head,node); 
            head = head.next; 
        }
        for(Map.Entry<Node,Node> entry : map.entrySet()){
             Node og = entry.getKey(); 
             Node clone = entry.getValue(); 
             clone.next = map.get(og.next); 
             clone.random = map.get(og.random);
        }
        return map.get(curr); 
    }
}
