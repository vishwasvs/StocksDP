public class BuyAndSellStocks1 {
    public static int stocks(int[] arr)
    {   
        int profit = 0;
        int min = arr[0];

        for(int i =1;i<arr.length;i++)
        {
            profit = Math.max(arr[i]-min,profit);
            min = Math.min(min,arr[i]);
        }
        return profit;
    }
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
       int profit =  stocks(arr);
       System.out.println(profit);
    }    
}
