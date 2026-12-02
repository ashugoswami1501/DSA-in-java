class Solution {
    public boolean top(char a,char b){
        if(a=='('&&b==')') return true;
        else if(a=='['&&b==']') return true;
        else if(a=='{'&&b=='}') return true;
        else return false;
    }
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                st.push(ch);
            }
            else{
                if(st.isEmpty())
                return false;
                else{
                    char t=st.peek();
                    if(top(t,ch)){
                        st.pop();
                    }
                    else{
                        return false;
                    }
                }
            }
            
        }
       return st.isEmpty();
    }
}