class Solution {
	public boolean checkInclusion(String s1, String s2) {
		if (s2.length() < s1.length())
			return false;
		HashMap<Character, Integer> freq1 = new HashMap<>();
		for (char c : s1.toCharArray())
			freq1.put(c, freq1.getOrDefault(c, 0) + 1);
		int l = 0;
		int r = s1.length() - 1;
		String substring = s2.substring(l, r + 1);
		HashMap<Character, Integer> freq2 = new HashMap<>();
		for (char c : substring.toCharArray())
			freq2.put(c, freq2.getOrDefault(c, 0) + 1);

		int need = freq1.size();
		int have = 0;
		for (Map.Entry<Character, Integer> entry : freq1.entrySet()) {
			char key = entry.getKey();
			int value = entry.getValue();
			if (freq2.containsKey(key) && freq2.get(key) == value) {
				have++;
			}
		}
		if (have == need)
			return true;
		r++;
		while (r < s2.length()) {
			char firstchar = s2.charAt(l);

			boolean status = false;
			if (freq1.containsKey(firstchar) && freq1.get(firstchar) == freq2.get(firstchar))
				status = true;
			freq2.put(firstchar, freq2.get(firstchar) - 1);
			if (freq2.get(firstchar) == 0)
				freq2.remove(firstchar);
			if (freq1.containsKey(firstchar) && freq1.get(firstchar) != freq2.get(firstchar) && status)
				have--;
			if (freq1.containsKey(firstchar) && freq1.get(firstchar) == freq2.get(firstchar) && !status)
				have++;
			l++;

			status = false;
			char lastchar = s2.charAt(r);
			if (freq1.containsKey(lastchar) && freq1.get(lastchar) == freq2.get(lastchar))
				status = true;
			freq2.put(lastchar, freq2.getOrDefault(lastchar, 0) + 1);
			if (freq1.containsKey(lastchar) && freq1.get(lastchar) != freq2.get(lastchar) && status)
				have--;
			else if (freq1.containsKey(lastchar) && (freq1.get(lastchar) == freq2.get(lastchar)) && !(status))
				have++;
			r++;
			if (have == need)
				return true;
		}

		return false;
	}
}