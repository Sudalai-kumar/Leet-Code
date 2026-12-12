class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long max1=Integer.MIN_VALUE;;
        long max2=max1;
        for(int i=0;i<n;i++){
            int num=Math.abs(nums[i]);
            if(max1<num){
                max2=max1;
                max1=num;
            }
            else if(max2<num){
                max2=num;
            }
        }
        // System.out.println(max1+" "+max2);
        long res=max1*max2*100000;
        return res;
    }
}