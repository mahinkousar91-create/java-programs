class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
       HashMap<Integer,Integer>map=new HashMap<>();
       int count=0;
       int sum=0;
       map.put(0,1);
       for(int i=0;i<nums.length;i++){
        if(nums[i]%2!=0){
            sum++;
        }
        int req=sum-k;
        if(map.containsKey(req)){
            count+=map.get(req);
        }
        map.put(sum,map.getOrDefault(sum,0)+1);
       } 
       return count;
    }
}