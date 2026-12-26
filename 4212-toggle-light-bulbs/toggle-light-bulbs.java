class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        Collections.sort(bulbs);
        List<Integer> res=new ArrayList<>();
        int idx=-1;
        for(int i=0;i<n;i++){
            if(idx==-1 || bulbs.get(i)!=res.get(idx)){
                res.add(bulbs.get(i));
                idx++;
            }else if(bulbs.get(i)==res.get(idx)){
                res.remove(idx--);
            } 
        }
        return res;
    }
}