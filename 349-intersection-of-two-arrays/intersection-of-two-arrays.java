class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        HashSet<Integer> res=new HashSet<>();
        HashSet<Integer> set=new HashSet<>();
        
        for(int i=0;i<n;i++){
            set.add(nums1[i]);
        }
        for(int i=0;i<m;i++){
            if(set.contains(nums2[i])){
                res.add(nums2[i]);
            }
        }
        int[] ans = new int[res.size()];
        int index = 0;
        for (int num : res) {
            ans[index++] = num;
        }
        return ans;
    }
}