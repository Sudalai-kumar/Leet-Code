class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        char[] h=hamsters.toCharArray();
        int res=0;
        int l=-2;
        for(int i=0;i<n;i++){
            if(h[i]!='H' || l==i-1){
                continue;
            }
            if(i+1<n && h[i+1]=='.'){
                l=i+1;
            }
            else if(i-1>=0 && h[i-1]=='.'){
                l=i-1;
            }else{
                return -1;
            }
            res++;
        }
        return res;
    }
}