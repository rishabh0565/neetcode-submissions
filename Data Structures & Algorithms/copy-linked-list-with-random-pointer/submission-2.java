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
        HashMap<Node,Node> map = new HashMap<>(); 
        Node curr = head; 
        while(head!=null){
            map.put(head,new Node(head.val));
            head = head.next; 
        }
        for(Map.Entry<Node,Node> entry: map.entrySet()){
            Node key = entry.getKey();
            Node value = entry.getValue(); 
             value.next = map.containsKey(key.next) ? map.get(key.next):null; 
             value.random =  map.containsKey(key.random) ? map.get(key.random):null;
        }
        return map.get(curr); 

    }
}
