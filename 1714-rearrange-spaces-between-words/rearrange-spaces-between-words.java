class Solution {
    public String reorderSpaces(String text) {
        int spaces=0;
        for(int i=0;i<text.length();i++){
            if(text.charAt(i)==' '){
                spaces++;
            }
        }
        int between=0;
        int extra=spaces;
        String words[]=text.trim().split("\\s+");
        int n= words.length;
        StringBuilder sb=new StringBuilder();
        if(n>1){
            between=spaces/(n-1);
            extra=spaces%(n-1);
        }
        for(int i=0;i<n;i++){
            sb.append(words[i]);
            if(i<n-1){
                for(int j=0;j<between;j++){
                    sb.append(' ');
                }
            }
        }
        for(int i=0;i<extra;i++){
            sb.append(' ');

        }
        return sb.toString();

        
    }
}