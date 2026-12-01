class Solution {
    public long repairCars(int[] ranks, int cars) {
        long maxRank = 0;
        for(int val : ranks) maxRank = Math.max(val, maxRank);

        int[] freqRank = new int[101];
        for(int val : ranks) freqRank[val]++;

        long low = 1, high = maxRank * cars * cars;

        long ans = high;

        while(low <= high){
            long mid = low + (high - low)/2;

            if(check(mid,cars,freqRank)){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }

    private boolean check(long time, int cars, int[] freqRank){
        long possibleRepairing = 0;

        for(int i=1;i<=100;i++){
            possibleRepairing += (long)Math.sqrt(time/i)* freqRank[i];
        }

        return possibleRepairing >= (long)cars;
    }
}  