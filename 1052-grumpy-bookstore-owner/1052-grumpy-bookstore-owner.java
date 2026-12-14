class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int max=0;
        int sum=0;
        int left=0;
        int totalcust=0;
         for(int i=0;i<customers.length;i++){
            if(grumpy[i]==0){
                totalcust+=customers[i];
            }
         }
        for(int right=0;right<grumpy.length;right++){
            if(grumpy[right]==1){
            sum+=customers[right];
            }
            if(right-left+1==minutes){
                
                max=Math.max(max,sum);
                if(grumpy[left]==1){
                sum-=customers[left];
                }
                left++;

            }
        }
       return totalcust+max;
    }
     
}
