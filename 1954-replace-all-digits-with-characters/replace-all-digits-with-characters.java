class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int j=0;
        for(int i=0;i<s.length();i=i+2){
            char ch=s.charAt(i);
            sb.append(ch);
            if(i+1<s.length()) {j= 97+(ch-'a')+(s.charAt(i+1)-'0');
            sb.append((char)j);}
        }
        return sb.toString();
    }
}