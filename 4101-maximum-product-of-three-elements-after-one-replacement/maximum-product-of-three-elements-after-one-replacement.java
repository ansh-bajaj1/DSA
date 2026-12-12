class Solution {
    public long maxProduct(int[] nums) {
        int m1=Integer.MIN_VALUE;
        int m2 = Integer.MIN_VALUE;
        for(int i:nums){
            if(Math.abs(i)>m1){
                m2=m1;
                m1=Math.abs(i);
            }
            else if(Math.abs(i)>m2){
                m2=Math.abs(i);
            }
        }
        return (long)100000*m1*m2;
    }
}