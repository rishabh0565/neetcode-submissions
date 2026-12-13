class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashMap<Character, Integer> have = new HashMap<>();
        HashMap<Character, Integer> need = new HashMap<>();

        int l = 0, r = 0;

        // build have map from s1
        for (int i = 0; i < s1.length(); i++) {
            have.put(s1.charAt(i),
                     have.getOrDefault(s1.charAt(i), 0) + 1);
        }

        while (r < s2.length()) {

            // ALWAYS expand first
            char rc = s2.charAt(r);
            need.put(rc, need.getOrDefault(rc, 0) + 1);
            r++;

            // shrink if window too big
            if (r - l > s1.length()) {
                char lc = s2.charAt(l);
                int val = need.get(lc);
                if (val == 1) need.remove(lc);
                else need.put(lc, val - 1);
                l++;
            }

            // check only when window size matches
            if (r - l == s1.length()) {
                if (need.equals(have)) {
                    return true;
                }
            }
        }

        return false;
    }
}
