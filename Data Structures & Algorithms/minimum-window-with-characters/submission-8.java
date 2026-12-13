class Solution {

    public static String minWindow(String s, String t) {

        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> have = new HashMap<>();

        int[] result = new int[2];
        int size = Integer.MAX_VALUE;

        // FIX 1: build need map from t (not s)
        for (int i = 0; i < t.length(); i++) {
            need.put(t.charAt(i), need.getOrDefault(t.charAt(i), 0) + 1);
        }

        int l = 0, r = 0;
        int needVal = need.size();
        int haveVal = 0;

        while (r < s.length()) {

            // expand window
            char rc = s.charAt(r);
            have.put(rc, have.getOrDefault(rc, 0) + 1);

            if (need.containsKey(rc) && have.get(rc).intValue() == need.get(rc).intValue()) {
                haveVal++;
            }

            // shrink window when valid
            while (haveVal == needVal) {

                if (r - l + 1 < size) {
                    size = r - l + 1;
                    result[0] = l;
                    result[1] = r;
                }

                char lc = s.charAt(l);

                if (need.containsKey(lc)) {
                    have.put(lc, have.get(lc) - 1);

                    // FIX 2: decrease haveVal when window becomes invalid
                    if (have.get(lc) < need.get(lc)) {
                        haveVal--;
                    }
                } else {
                    have.put(lc, have.get(lc) - 1);
                }

                l++;
            }

            r++;
        }

        // FIX 3: handle no valid window
        return size == Integer.MAX_VALUE ? "" : s.substring(result[0], result[1] + 1);
    }
}
