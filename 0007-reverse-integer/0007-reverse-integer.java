class Solution {
    public int reverse(int x) {
        int rn=0;
        while (x != 0) {
            int pop=x%10;
            if(rn>Integer.MAX_VALUE/10 || rn<Integer.MIN_VALUE/10){
                return 0;
            }
                rn=rn*10+pop;
                x/=10;
            
        }
       return rn;
    }
}