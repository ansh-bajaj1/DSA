class Solution {
    public int secondHighest(String s) {
        int m1=-1,m2=-1;
        for(char i:s.toCharArray()){
            if(Character.isDigit(i)){
                int n = i-'0';
                if(n>m1){
                    m2=m1;
                    m1=n;
                }
                else if(n>m2 && n!=m1){
                    m2=n;
                }
            }
        }
        return m2;
    }
    
}