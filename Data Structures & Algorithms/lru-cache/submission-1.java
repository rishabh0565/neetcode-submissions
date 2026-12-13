class ListNode{
    int val ; 
    int key; 
    ListNode next; 
    ListNode prev; 
    ListNode(){
         
    }
    ListNode(int val, int key){
        this.val = val; 
        this.key = key; 
    }
}

class LRUCache {
    HashMap<Integer,ListNode> cache ; 
    int capacity ;
    ListNode lru = new ListNode(0,0); 
    ListNode mru = new ListNode(0,0);  
    public LRUCache(int capacity) {
        this.cache = new HashMap<>(); 
        this.capacity =  capacity; 
        this.lru.next = mru; 
        this.mru.prev = lru; 
    }
    
    public int get(int key) {
        if(cache.containsKey(key)){
            ListNode node =  cache.get(key); 
            removeLRU(node); 
            addAsMRU(node); 
            return node.val; 
        }
        return -1; 
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            ListNode node = cache.get(key); 
            node.val = value; 
            removeLRU(node); 
            addAsMRU(node); 
        }
       else {
            if(capacity == cache.size()){
             cache.remove(lru.next.key); 
             removeLRU(lru.next);
             cache.put(key, new ListNode(value,key)); 
             addAsMRU(cache.get(key)); 
            }
            else{
            cache.put(key, new ListNode(value,key)); 
            addAsMRU(cache.get(key)); 
            }
        }
    }
    public void removeLRU(ListNode node){
        node.prev.next = node.next; 
        node.next.prev = node.prev; 
    }
    public void addAsMRU(ListNode node){
        mru.prev.next = node; 
        node.next = mru; 
        node.prev = mru.prev;
        mru.prev = node; 
    }
}
