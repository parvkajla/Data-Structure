class Solution {
    public int mirrorDistance(int n) {
        int temp=n;
        int m=0;
        while(temp>0){
            m=m*10+(temp%10);
            temp/=10;
        }
        return Math.abs(m-n);
    }
}