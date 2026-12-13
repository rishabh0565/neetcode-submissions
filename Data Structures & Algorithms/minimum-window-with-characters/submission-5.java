class Solution {
    
	public  String minWindow(String s, String t) {
		HashMap<Character, Integer> freq2 = new HashMap<>();
		HashMap<Character, Integer> freq1 = new HashMap<>();
		if (t.length() > s.length())
			return "";
		for (char c : t.toCharArray())
			freq2.put(c, freq2.getOrDefault(c, 0) + 1);
		int have = 0;
		int need = freq2.size();

		int l = 0;
		int[] res = new int[] { 0, 0 };
		int min = Integer.MAX_VALUE;
		for (int r = 0; r < s.length(); r++) {
			char c = s.charAt(r);
			if (freq2.containsKey(c)) {
				freq1.put(c, freq1.getOrDefault(c, 0) + 1);

				if (freq1.get(c) == freq2.get(c))
					have++;

				while (have == need) {
					if (min > r - l + 1) {
						res[0] = l;
						res[1] = r;
						min = r - l + 1;
					}
					char m = s.charAt(l);
					if (freq1.containsKey(m)) {
							freq1.put(m, freq1.getOrDefault(m, 0) - 1);
							if (freq1.get(m) < freq2.get(m)) {
								have--;
							}
						} 
					

					l++;
				}
			}
		}
		return (min == Integer.MAX_VALUE) ? "" : s.substring(res[0], res[1] + 1);
	}
}
