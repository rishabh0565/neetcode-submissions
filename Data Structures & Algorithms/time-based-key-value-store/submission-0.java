class TimeMap {
   HashMap<String,TreeMap<Integer,String>> map; 
    public TimeMap() {
        map = new HashMap<>(); 
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            TreeMap<Integer, String> internalMap = new TreeMap<>();
            internalMap.put(timestamp, value); 
            map.put(key , internalMap);
        }
        else {
          TreeMap<Integer, String> internalMap  =  map.get(key);  
            internalMap.put(timestamp, value); 
            map.put(key , internalMap);  
        }
    }
    
    public String get(String key, int timestamp) {
        if(map.containsKey(key)){
         TreeMap<Integer, String> internalMap =     map.get(key);
          Map.Entry<Integer,String> entry = internalMap.floorEntry(timestamp); 
          return entry == null ? "" : entry.getValue(); 
        }  
        return ""; 
    }
}
