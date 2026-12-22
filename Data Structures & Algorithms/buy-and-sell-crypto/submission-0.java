class Solution {
    public int maxProfit(int[] prices) {
        int buying  = prices[0];
        int profit =0;
        for(int i =0;i<prices.length;i++){
            if(prices[i]<buying){
                buying=prices[i];
            }
            else {
                int current = prices[i]-buying;
                if(current>profit){
                    profit=current;
                }
            }
        }
        return profit;
    }
}
