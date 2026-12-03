class Solution {
    public int maxProfit(int[] prices) {
        int a = prices[0];
        int sell = 0;
        for (int i = 1; i < prices.length; i++) {
            if (a > prices[i]) {
                a = prices[i];
            }
            int b = prices[i] - a;
            if (sell < b) {
                sell = b;
            }
        }
        return sell;
    }
}