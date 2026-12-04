class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();
        int i = 0;
        int j = n - 1;

        while(i <= j){

            char ci = s.charAt(i);
            char cj = s.charAt(j);

            if(ci == cj) return i;

            i++;
            j--;
        }
        
        return -1;
    }
}