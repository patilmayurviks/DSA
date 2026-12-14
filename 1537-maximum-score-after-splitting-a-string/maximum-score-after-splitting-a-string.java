class Solution {
    public int maxScore(String s) {
        int ones=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                ones++;
            }
        }
        int zeros=0;
        int max=0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='0'){
                zeros++;
            }else{
                ones--;
            }
            int score=zeros+ones;
            max=Math.max(max,score);
        }
        return max;
        
    }
}