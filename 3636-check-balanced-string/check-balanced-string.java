class Solution {
    public boolean isBalanced(String num) {
        int sume=0, sumo=0;
        for (int i=0;i<num.length();i++) {
            int digit=num.charAt(i)-'0';
            if(i%2==0) {
                sumo+=digit;
            } else{
                sume+=digit;
            }
        }
        return sume==sumo;
    }
}