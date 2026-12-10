class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap <Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int s=operations[i][0];
            int e=operations[i][1];
            int k=map.get(s);
            map.remove(nums[k]);
            nums[k]=e;
            map.put(nums[k],k);
        }
        return nums;
    }
}