class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int res=0;
        for(int i=0;i<nums.length;i++){
            long product=1;
            for(int j=i;j<nums.length;j++){
               product*=nums[j];
               if(product<k){
                res++;
               }else{
                break;
               }
            }
        }
        return res;
        
    }
}