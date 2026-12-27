class Solution {
    public String frequencySort(String s) {
        int n=s.length();
        HashMap<Character,Integer> count=new HashMap<>();
        for(char ch:s.toCharArray()){
            count.put(ch,count.getOrDefault(ch,0)+1);
        }
        List<Character>[] bucket=new ArrayList[n+1];
        for(Map.Entry<Character,Integer> entry : count.entrySet()){
            char ch=entry.getKey();
            int freq=entry.getValue();
            if(bucket[freq]==null){
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(int i=n;i>0;i--){
            if(bucket[i]==null){
                continue;
            }
            for(char ch:bucket[i]){
                for(int j=0;j<count.get(ch);j++)
                    sb.append(ch);
            }
        }
        return sb.toString();
    }
}