class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int m=operations.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<m;i++){
            if(map.containsKey(operations[i][0])){
                int idx=map.get(operations[i][0]);
                map.remove(operations[i][0]);
                map.put(operations[i][1],idx);
            }
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            nums[entry.getValue()]=entry.getKey();
        }
        return nums;
    }
}