class Solution {
    public int minLights(int[] l) {
        int n=l.length;
        int bright[]=new int[n];
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (l[i] > 0) {
                int low = Math.max(0, i - l[i]);
                int high = Math.min(n - 1, i + l[i]);
                diff[low]++;
                diff[high + 1]--;
            }  
        }
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            bright[i] = active > 0 ? 1 : 0;
        }
        // for(int i=0;i<n;i++){
        //     System.out.print(bright[i]+" ");
        // }
        int bulbs=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(bright[i]==0){
                // System.out.println("hi");
                count++;
            }else{
                bulbs+=(count%3==0)?count/3:(count/3)+1;
                count=0;
            }
        }
        if(count>0) bulbs+=(count%3==0)?count/3:(count/3)+1;
        return bulbs;
    }
}