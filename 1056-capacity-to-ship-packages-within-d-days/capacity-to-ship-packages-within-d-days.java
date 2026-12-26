class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;
        for(int w : weights){
            low=Math.max(low,w);
            high+=w;
        }
        while(low<high){
            int mid=low+(high-low)/2;
            int reqdays=1;
            int load=0;
            for(int weight:weights){
                if(load+weight>mid){
                    reqdays++;
                    load=0;

                }
                load+=weight;

            }
            if(reqdays<=days){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}