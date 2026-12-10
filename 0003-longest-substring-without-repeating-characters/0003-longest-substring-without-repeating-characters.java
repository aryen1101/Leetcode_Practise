class Solution {
    public int lengthOfLongestSubstring(String s) {


        int n = s.length();

        int start = 0;
        int count = 0;
        int max = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0 ; i < n ; i++){

            char ch = s.charAt(i);

            if(map.containsKey(ch) && map.get(ch) >= start){

                start = map.get(ch) + 1;
                count = i - start;
            }

            count++;
            map.put(ch, i);
            

            max = Math.max(max, count);
        }

        return max;
        
    }
}