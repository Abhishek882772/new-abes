class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0; int k=0;
        while(i<s.length()){
            String j=words[k];
                if(i+j.length() >s.length()) break;
                if(s.substring(i,i+j.length()).equals(j)){
                    i=i+j.length();
                }
                else break;
                k++;
                if(k==words.length) break;
        }
        return i==s.length()? true: false;
    }
}