class Solution {
    public int maxProfit(int[] prices) {
        int minbuy = prices[0];
        int maxsell = 0;

        for(int i=1; i<prices.length;i++)
        {
            if(prices[i]<minbuy)
            {
                minbuy = prices[i];
            }
            int sell = prices[i] - minbuy;

            if(maxsell < sell)
            {
                maxsell = sell;
            }
        }
        return maxsell;
    }
}