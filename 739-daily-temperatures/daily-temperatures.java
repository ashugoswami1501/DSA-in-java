class Solution {
    public int[] dailyTemperatures(int[] t) {
        int[] res=new int[t.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<t.length;i++){
            while(st.size()!=0&&t[st.peek()]<t[i]){
                int pop=st.pop();
                res[pop]=i-pop;
            }
            st.push(i);
        }
        return res;
    }
}