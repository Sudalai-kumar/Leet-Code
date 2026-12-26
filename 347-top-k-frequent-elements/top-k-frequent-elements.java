class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            count.put(nums[i],count.getOrDefault(nums[i],0)+1);
        }
        int res[]=new int[k];
        List<Integer>[] bucket=new ArrayList[nums.length+1];
        for(Map.Entry<Integer,Integer> entry:count.entrySet()){
            int freq=entry.getValue();
            int num=entry.getKey();
            if(bucket[freq]==null){
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(num);
        }
        int idx=0;
        for(int i=nums.length;i>0 && idx<k;i--){
            if(bucket[i]==null) continue;
            for(int num:bucket[i]){
                res[idx++]=num;
            }
        }
        return res;
    }
}