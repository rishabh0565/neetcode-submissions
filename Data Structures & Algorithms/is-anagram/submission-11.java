class Solution {
    public boolean isAnagram(String s, String t) {
        
		HashMap<Character, Integer> map1 = new HashMap<>();
		HashMap<Character, Integer> map2 = new HashMap<>();
		for (char c : s.toCharArray())
			map1.put(c, map1.getOrDefault(c, 0) + 1);
		for (char c : t.toCharArray())
			map2.put(c, map2.getOrDefault(c, 0) + 1);
		if (map1.size() > map2.size()) {
			for (Map.Entry<Character, Integer> entry : map1.entrySet()) {
				if (map2.containsKey(entry.getKey())) {
					if (!(map2.get(entry.getKey()).equals(entry.getValue())))
						return false;
				} else {
					return false;
				}
			}
		}
		else {
			for (Map.Entry<Character, Integer> entry : map2.entrySet()) {
				if (map1.containsKey(entry.getKey())) {
					if (!(map1.get(entry.getKey()).equals(entry.getValue())))
						return false;
				} else {
					return false;
				}
			}
		}
		return true;
	 
    }
}
