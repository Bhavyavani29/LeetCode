class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            if(ch != ']')
                st.push(ch);
            else{
                StringBuilder sb = new StringBuilder();
                while(!st.isEmpty() && st.peek() != '['){
                    sb.append(st.pop());
                }
                st.pop();
                sb.reverse();
                StringBuilder count = new StringBuilder();
                while(!st.isEmpty() && Character.isDigit(st.peek())){
                    count.append(st.pop());
                }
                count.reverse();
                int con = Integer.parseInt(count.toString());
                String rep = sb.toString().repeat(con);
                for(char ch1 : rep.toCharArray()){
                    st.push(ch1);
                }
            }
        }
        StringBuilder res = new StringBuilder();
        for(char ch : st){
            res.append(ch);
        }
        return res.toString();
    }
}