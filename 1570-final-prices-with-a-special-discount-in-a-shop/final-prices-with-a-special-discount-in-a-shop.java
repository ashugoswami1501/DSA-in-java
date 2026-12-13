class Solution {
    public int[] finalPrices(int[] p) {
        Stack<Integer> st=new Stack<>();
        int res[]=p.clone();
        for(int i=0;i<p.length;i++){
            while(st.size()!=0&&p[st.peek()]>=p[i]){
                int pop=st.pop();
                res[pop]=p[pop]-p[i];
            }
            st.push(i);
        }
        return res;
    }
}