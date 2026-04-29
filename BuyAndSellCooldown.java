// public class BuyAndSellCooldown {
//     public static int stocks(int id,boolean nextbuy,int[] arr)
//     {
//         int n = arr.length;
//         if(id >=n) return 0;
//         int profit;

//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, false, arr);
//             int p2 = stocks(id+1, true, arr);

//             profit = Math.max(p1,p2);
//         }
//         else
//         {
//             int p3 = arr[id] + stocks(id+2, true, arr);
//             int p4 = stocks(id+1, false, arr);

//             profit = Math.max(p3,p4);
//         }

//         return profit;
//     }

//     public static void main(String[] args) {
//         int[] arr = {4,9,0,4,10};
//         boolean nextBuy = true;
//         int res = stocks(0,nextBuy,arr);
//         System.out.println(res);
//     }
    
// }

// import java.util.Arrays;

// public class BuyAndSellCooldown {
//     public static int stocks(int id,boolean nextbuy,int[] arr,int[][] dp)
//     {
//         int n = arr.length;
//         if(id >=n) return 0;
//         int profit;
//         int buy = nextbuy? 1:0;

//         if(dp[id][buy]!= -1) return dp[id][buy];

//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, false, arr,dp);
//             int p2 = stocks(id+1, true, arr,dp);

//             profit = Math.max(p1,p2);
//         }
//         else
//         {
//             int p3 = arr[id] + stocks(id+2, true, arr,dp);
//             int p4 = stocks(id+1, false, arr,dp);

//             profit = Math.max(p3,p4);
//         }

//         return dp[id][buy] = profit;
//     }

//     public static void main(String[] args) {
//         int[] arr = {4,9,0,4,10};
//         boolean nextBuy = true;
//         int[][] dp = new int[arr.length+1][2];
//         for(int[] rows: dp)
//         {
//             Arrays.fill(rows, -1);
//         }
//         int res = stocks(0,nextBuy,arr,dp);
//         System.out.println(res);
//     }
    
// }


public class BuyAndSellCooldown {
    public static int stocks(int[] arr)
    {
        int n = arr.length;
        int[][] dp = new int[n+2][2];
        for(int i= n-1;i>=0;i--)
        {
            for(int buy=0;buy<=1;buy++)
            {
                if(buy == 0)
                {
                    int p1 = -arr[i] + dp[i+1][1];
                    int p2 = dp[i+1][0];
                    dp[i][buy] = Math.max(p1,p2);
                }
                else
                {
                    int p3 = arr[i] + dp[i+2][0];
                    int p4 = dp[i+1][1];

                    dp[i][buy]= Math.max(p3,p4);
                }

            }
        }

        return dp[0][0];
    }

    public static void main(String[] args) {
        int[] arr = {4,9,0,4,10};
        
        int res = stocks(arr);
        System.out.println(res);
    }
    
}



       