class Solution {
    public List<String> generateParenthesis(int A) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> list = new ArrayList<>();
        generate(A , A , sb , list);
        Collections.reverse(list);
        return list;
        
    }

    public void generate(int open , int close , StringBuilder sb , List<String> list){
        if(close < 0 || open < 0 ) return;
        if(open == close){
            if(open == 0){
                list.add(sb.toString());
                return;
            }
            sb.append('(');
            generate(open - 1 , close , sb , list);
            sb.deleteCharAt(sb.length()-1);
        }else if(close > open){
            sb.append(')');
            generate(open , close - 1, sb , list);
            sb.deleteCharAt(sb.length()-1);
            sb.append('(');
            generate(open - 1 , close , sb , list);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}