public class maxProfitinStock {
    public static int maxProfit(int prices[]){
        int n=prices.length;
        int buyprice=Integer.MAX_VALUE;
        int maxprofit=0;

        for(int i=0;i<n;i++){
            if(buyprice<prices[i]){
                int profit=prices[i]-buyprice;
                maxprofit=Math.max(maxprofit,profit);
            }else{
                buyprice=prices[i];
            }
        }
        return maxprofit;
    }
    public static void main(String[] args) {
        int prices[]={7,1,4,6,5,8};
        System.out.println("maximum profit is:"+ maxProfit(prices));
    }
    
}
