class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles.length > h) return Integer.MAX_VALUE;

        int max = Arrays.stream(piles).max().getAsInt();

        int low = 0, high = max;// eating speed
        int ans = max;
        while(low <= high){

            int mid = low + (high - low)/2;

            if(check(mid,h,piles)){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }

        return ans;
    }

    private boolean check(int speed, int alwdHrs, int[] piles){
         int hrs = 0;

         for(int i = 0; i< piles.length; i++){
             
             hrs += Math.ceil((piles[i]*1.0)/speed);
         }
        
         return hrs <= alwdHrs;
    }
}