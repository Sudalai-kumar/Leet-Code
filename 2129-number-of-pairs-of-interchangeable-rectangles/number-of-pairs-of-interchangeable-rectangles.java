class Solution {
    public long interchangeableRectangles(int[][] r) {
        int n=r.length;
        HashMap<Integer,Double> map=new HashMap<>();
        HashMap<Double,Integer> freq=new HashMap<>();
        for(int i=0;i<n;i++){
            double ratio=(double)r[i][0]/r[i][1];
            freq.put(ratio,freq.getOrDefault(ratio,0)+1);
            map.put(i,ratio);
        }
        long res=0;
        for(int i=0;i<n;i++){
            double ratio=map.get(i);
            res+=freq.get(ratio)-1;
            freq.put(ratio,freq.get(ratio)-1);
        }
        return res;
    }
}