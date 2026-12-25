class Solution {
    public int flipLights(int n, int presses) {
        int count=0;
        if(n==1){
            if(presses==0) count= 1;
            else return 2;
        }else if(n==2){
            if(presses==0) count= 1;
            else if(presses==1) count= 3;
            else count= 4;
        }else if(n>=3){
            if(presses==0) count= 1;
            else if(presses==1) count= 4;
            else if(presses==2) count= 7;
            else count= 8;
        }
        return count;
    }
}