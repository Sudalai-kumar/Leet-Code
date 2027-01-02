class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        for(char ch:s.toCharArray()){
            if(ch>=48 && ch<=57){
                int digit=ch-48;
                if(digit>first){
                    second=first;
                    first=ch-48;
                }else if((digit>second) && (digit<first)){
                    second=digit;
                }
            }
        }
        return (second==-1)?-1:second;
    }
}