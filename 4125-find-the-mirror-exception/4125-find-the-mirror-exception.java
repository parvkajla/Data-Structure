class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for(int i:nums){
            s.add(i);
        }
        for(int i:nums){
            int rev= reverseDigits(i);
            if(!s.contains(rev)) return i;
        }
        return -1;
    }
    private int reverseDigits(int n){
        int k=0;
        while(n>0){
            int x= n%10;
            k=k*10+x;
            n=n/10;
            
        }
        return k;
    }
}