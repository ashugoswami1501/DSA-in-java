class Solution {
    public int smallestIndex(int[] arr) {
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            if(arr[i]>=10){
                while(arr[i]>0){
                    sum+=arr[i]%10;
                    arr[i]=arr[i]/10;
                }
            }
            else{
                sum=arr[i];
            }
            if(sum==i){
                min=Math.min(min,sum);
            }
        }
        if(min!=Integer.MAX_VALUE){
        return min;
        }
        else{
            return -1;
        }
    }
}