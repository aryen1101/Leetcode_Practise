class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++){

            char ch = s.charAt(i);

            if(ch >= 'a' && ch <= 'z'){
                sb.append(ch);
            }

            else if(ch >= '0' && ch <= '9'){

                char c = s.charAt(i-1);
                sb.append((char)(c + (ch - '0')));
            }
        }

        return sb.toString();
        
    }
}