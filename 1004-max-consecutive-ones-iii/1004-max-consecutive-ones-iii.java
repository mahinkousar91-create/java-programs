class Solution {
    public int longestOnes(int[] nums, int k) {
        int count=0;
        int maxLen=0;
        int left=0; 
        for(int rigth=0;rigth<nums.length;rigth++){
            if(nums[rigth]==0){
                count++;
            }
            while(count>k){
                if(nums[left]==0){
                    count--;
                }
                left++;
               
            }
             maxLen=Math.max(maxLen,rigth-left+1);
        }
        return maxLen;
    }
}