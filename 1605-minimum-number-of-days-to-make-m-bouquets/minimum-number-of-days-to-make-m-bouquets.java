class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        if((double)m*k>n){
            return -1;
        }
        int low=Integer.MAX_VALUE;
        int high=Integer.MIN_VALUE;
        for(int i : bloomDay){
            low=Math.min(low,i);
            high=Math.max(high,i);
        }
        while(low<high){
            int mid=low+(high-low)/2;
            int count=0;
            int bouquets=0;
            for(int days:bloomDay){
                if(days<=mid){
                    count++;
                    if(count==k){
                        bouquets++;
                        count=0;
                    }
                }else{
                    count=0;
                }
            }
            if(bouquets>=m){
                high=mid;
            }else{
                low=mid+1;
            }

        }
        return low;

        
    }
}