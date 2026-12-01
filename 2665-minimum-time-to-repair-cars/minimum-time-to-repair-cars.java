class Solution {
    public long repairCars(int[] ranks, int cars) {
        long maxRank = 0;
        for(int val : ranks) maxRank = Math.max(val, maxRank);

        long low = 1, high = maxRank * cars * cars;

        long ans = high;

        while(low <= high){
            long mid = low + (high - low)/2;

            if(check(mid,cars,ranks)){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }

    private boolean check(long time, int cars, int[] rank){
        long possibleRepairing = 0;

        for(int r : rank){
            possibleRepairing += (long)Math.sqrt(time/r);
        }

        return possibleRepairing >= (long)cars;
    }
}  