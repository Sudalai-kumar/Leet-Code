class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> count=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            count.put(arr[i],count.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(count.get(arr[i])==1) k--;
            if(k==0) return arr[i];
        }
        return "";
    }
}