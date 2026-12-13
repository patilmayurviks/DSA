class Solution {
    public String modifyString(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='?'){
                sb.append(s.charAt(i));

            }else{
                for(char ch ='a';ch<='z';ch++){
                    if((sb.length()==0 || sb.charAt(sb.length()-1)!=ch)&& (i==s.length()-1 || s.charAt(i+1)!=ch)){
                        sb.append(ch);
                        break;
                    }
                }

            }
        }
        return sb.toString();
    }
}