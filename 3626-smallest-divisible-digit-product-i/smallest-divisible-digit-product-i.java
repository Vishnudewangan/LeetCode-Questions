class Solution {
    public int smallestNumber(int n, int t) {
         int currentNum = n;
        
        while (true) {
            int product = getDigitProduct(currentNum);
            
            if (product % t == 0) {
                return currentNum;
            }
            
            currentNum++;
        }
    }
     private int getDigitProduct(int num) {
        if (num == 0) return 0;
        
        int product = 1;
        while (num > 0) {
            product *= (num % 10);
            num /= 10;
        }
        return product;
    }
}