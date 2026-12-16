class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int ans=1;
        int pref[]=new int[n];
        pref[0]=1;
        int suff[]=new int[n];
        suff[n-1]=1;
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                pref[i]=pref[i-1]+1;
            }else{
                pref[i]=1;
            }
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                suff[i]=suff[i+1]+1;
            }else{
                suff[i]=1;
            }
        }
        int pmax=0,smax=0;
        for(int i=0;i<n;i++){
            pmax=Math.max(pmax,pref[i]);
            smax=Math.max(smax,suff[i]);
        }
        ans=Math.max(pmax,smax);
        for(int i = 0; i < n; i++) {
            if(i > 0) {
                ans = Math.max(ans, pref[i-1] + 1);
            }
            if(i < n-1) {
                ans = Math.max(ans, suff[i+1] + 1);
            }
            if(i > 0 && i < n-1 && nums[i-1] <= nums[i+1]) {
                ans = Math.max(ans, pref[i-1] + 1 + suff[i+1]);
            }
        }
        return ans;
    }
}