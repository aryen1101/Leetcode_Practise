
class Solution {
    public String minWindow(String s, String t) {

        int n = s.length();
        int m = t.length();

        if(m > n) return "";

        int minLen = Integer.MAX_VALUE;
        int left = 0;
        int start = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < m; i++) {

            char ch = t.charAt(i);

            if(map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }
            else {
                map.put(ch, 1);
            }
        }

        int count = t.length();

        for(int right = 0; right < n; right++) {

            char ch = s.charAt(right);

            if(map.containsKey(ch) && map.get(ch) > 0) {
                count--;
            }

            if(map.containsKey(ch)) {
                map.put(ch, map.get(ch) - 1);
            }

            while(count == 0) {

                int len = right - left + 1;

                if(len < minLen) {
                    minLen = len;
                    start = left;
                }

                char c = s.charAt(left);

                if(map.containsKey(c)) {
                    map.put(c, map.get(c) + 1);

                    if(map.get(c) > 0) {
                        count++;
                    }
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
