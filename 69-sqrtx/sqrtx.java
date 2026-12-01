class Solution {
    public int mySqrt(int x) {
        if(x == 0) 
            return 0;
        long r=x;
        while(true){
            long r_n=(r+x/r)/2;
            if(r_n>=r){
                return (int) r;
            }
            r=r_n;

        }
    }
}