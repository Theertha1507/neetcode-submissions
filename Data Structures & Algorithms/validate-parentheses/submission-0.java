class Solution {
    public boolean isValid(String s) {
        Stack <Character> st = new Stack<>();
        for (char c : s.toCharArray()){
            if (c=='('||c=='{'||c=='['){
                st.push(c);
            }
            else{
                if(st.isEmpty()){
                    return false;
                }
                char start = st.pop();
                if (start=='('&& c!=')'){
                    return false;
                }
                if (start=='{'&& c!='}'){
                    return false;
                }
                if (start=='['&& c!=']'){
                    return false;
                }
            }
        }
        return st.isEmpty();

    }
}
