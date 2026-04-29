// public class BuyAndSellWIthFee {
//     public static int stocks(int id,boolean nextBuy,int[] arr,int fee)
//     {
//         int n = arr.length;
//         if(id == n) return 0;
//         int profit;

//         if(nextBuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, false, arr,fee);
//             int p2 = stocks(id+1, true, arr,fee);

//             profit = Math.max(p1,p2);
//         }
//         else{
//             int p3 = arr[id] - fee + stocks(id+1, true, arr,fee);
//             int p4 = stocks(id+1, false, arr,fee);

//             profit = Math.max(p3,p4);
//         }

//         return profit;
//     }

//     public static void main(String[] args) {
//         int[] arr = {1,3,2,8,4,9};
//         boolean nextBuy = true;
//         int res = stocks(0,nextBuy,arr,2);
//         System.out.println(res);
//     }
    
// }

// import java.util.Arrays;

// public class BuyAndSellWIthFee {
//     public static int stocks(int id,boolean nextBuy,int[] arr,int fee,int[][] dp)
//     {
//         int n = arr.length;
//         if(id == n) return 0;
//         int profit;
//         int buy = nextBuy?1:0;

//         if(dp[id][buy]!=-1) return dp[id][buy];

//         if(nextBuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, false, arr,fee,dp);
//             int p2 = stocks(id+1, true, arr,fee,dp);

//             profit = Math.max(p1,p2);
//         }
//         else{
//             int p3 = arr[id] - fee + stocks(id+1, true, arr,fee,dp);
//             int p4 = stocks(id+1, false, arr,fee,dp);

//             profit = Math.max(p3,p4);
//         }

//         return dp[id][buy] = profit;
//     }

//     public static void main(String[] args) {
//         int[] arr = {1,3,2,8,4,9};
//         int[][] dp = new int[arr.length+1][2];

//         for(int[] row : dp)
//         {
//             Arrays.fill(row, -1);
//         }

//         boolean nextBuy = true;
//         int res = stocks(0,nextBuy,arr,2,dp);
//         System.out.println(res);
//     }
    
// }


public class BuyAndSellWIthFee {
    public static int stocks(int[] arr,int fee)
    {
        int n = arr.length;
        int[][] dp = new int[arr.length+1][2];

        for(int i=n-1;i>=0;i--)
        {
            for(int buy=0;buy<=1;buy++)
            {
                if(buy==0)
                {
                    int p1 = -arr[i] + dp[i+1][1];
                    int p2 = dp[i+1][0];
                    dp[i][buy] = Math.max(p1,p2);
                }
                else{
                    int p3 = arr[i] - fee + dp[i+1][0];
                    int p4 = dp[i+1][1];
                    dp[i][buy] = Math.max(p3,p4);
                }
            }
        }
        return dp[0][0];
    }

    public static void main(String[] args) {
        int[] arr = {1,3,2,8,4,9};

        int res = stocks(arr,2);
        System.out.println(res);
    }
    
}



