public class stock_buyAnDsell {
   public static int bruteforce(int prices[]){
        int maxprofit=0;

        int buy=0;
        int sale=0;
        for(int i=0;i<prices.length;i++){
            int profit=0;
            for(int j=i;j<prices.length;j++){          //or j=i+1 unnecessary to check what profit we get if we buy and sell on the same day its alwasy 0=int maxproit=0
                profit=prices[j]-prices[i];
                if(maxprofit<profit){
                    maxprofit=profit;
                    buy=i;
                    sale=j;

                }
              
            }
            
        }
        System.out.println("buy ="+ buy);
        System.out.println("sale ="+ sale);
        return maxprofit;
    }
    public static int optimal(int prices[]){

        int minPrice = prices[0];//why?cuz we need min price so far,since elements are positive 0 would remain forever and we get the wrong answer
        int minDay = 0;

        int maxProfit = 0;

        int buyDay = 0;
        int sellDay = 0;

        for (int i = 1; i < prices.length; i++) {

            // Profit if we sell today
            int profit = prices[i] - minPrice;

            // Found a better profit
            if (profit > maxProfit) {
                maxProfit = profit;
                buyDay = minDay;//initially minday = 0(index=0)
                sellDay = i;
            }

            // Found a cheaper buying price
            if (prices[i] < minPrice) {//if we never found prices[i] smaller than minprice then minday stays 0,index=0 that works 
                minPrice = prices[i];
                minDay = i;
            }
        }

        System.out.println("Buy Day   : " + buyDay);
        System.out.println("Sell Day  : " + sellDay);
        System.out.println("Buy Price : " + prices[buyDay]);
        System.out.println("Sell Price: " + prices[sellDay]);

        return maxProfit;
    }

   

    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};

        System.out.println(bruteforce(prices));
        System.out.println(optimal(prices));
        



    }
}
