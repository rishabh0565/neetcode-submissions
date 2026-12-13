class LRUCache {
    Node lru = new Node(0); 
    Node mru = new Node(0);
    int length = 0 ; 
    HashMap<Integer, Node> map = new HashMap<>(); 
    public LRUCache(int capacity) {
        length = capacity; 
        lru.next = mru; 
        mru.prev = lru; 
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            // remove ll current index 
           Node node =  map.get(key); 
            removeFromLL(node); 
            // add it as a MRU
             addAsMru(node);
            return node.val;
        }
        else { 
            // do nothing
           return  -1; 
        }
    }

    public void removeFromLL(Node node){

        node.prev.next  = node.next; 
        node.next.prev = node.prev; 
    }

    public void addAsMru(Node node){
         Node last =  mru.prev; 
         last.next = node; 
         node.prev = last; 
         node.next = mru; 
         mru.prev = node; 
    }
    
    public void put(int key, int value) {
         if(map.containsKey(key)){
            Node node = map.get(key);
            node.val = value;
             removeFromLL(node);   
             addAsMru(node); 
        }
        else if(map.size() == length){
             map.remove(lru.next.key); 
             removeFromLL(lru.next);
             map.put(key, new Node(key,value)); 
             addAsMru(map.get(key)); 
        }
        else{
            map.put(key, new Node(key,value));
            addAsMru(map.get(key)); 
        }
    }
}

class Node {
     int val ; 
     int key ; 
     Node next ; 
     Node prev; 

     public Node(){
         
     }
     public Node(int val){
         this.val = val ; 
     } 
     public Node(int key, int val){
         this.key = key ; 
         this.val = val; 
     }
}
