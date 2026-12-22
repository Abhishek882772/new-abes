class Solution {
    public int minDeletion(String s, int k) {
      int[] arr=new int[26];
      for(char c:s.toCharArray()){
        arr[c-'a']++;
      }  
      Arrays.sort(arr);
      int size=26;
      int j=0;
      while(arr[j]==0){
        size--;
        j++;
      }
      int ans=0;
      while(size>k){
        ans+=arr[j];
        size--;
        j++;
      }
      return ans;
    }
}