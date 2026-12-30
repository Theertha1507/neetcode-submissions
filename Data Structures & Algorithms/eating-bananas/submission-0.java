class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end =0;
        for (int i =0;i<piles.length;i++){
            end = Math.max(end,piles[i]);
        }
        while(start<=end){
            int mid = start+(end-start)/2;
            long hrs =0;// mid = eating speed
                        // hrs = total time taken 
            for (int i =0 ;i<piles.length;i++){
                hrs+=(long)Math.ceil((double)piles[i]/mid);
            }
            if(hrs>h){
                start=mid+1;// too slow we have to inc speed
                
            }
            else{
                end = mid-1;
            }
        }
        return start;
    }
}
