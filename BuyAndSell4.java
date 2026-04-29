// public class BuyAndSell4 {
//     public static int stocks(int id,int k,int[] arr,boolean nextbuy)
//     {
//         int n = arr.length;

//         if(id==n || k==0) return 0;

//         int profit = 0;

//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, k, arr, false);
//             int p2 = stocks(id+1,k,arr,true);

//             profit = Math.max(p1, p2);
//         }
//         else
//         {
//             int p3 = arr[id] + stocks(id+1, k-1, arr, true);
//             int p4 = stocks(id+1,k,arr,false);

//             profit = Math.max(p3,p4);
//         }

//         return profit;
//     }
//     public static void main(String[] args) {
//         int[] arr = {2,4,1};
//         boolean nextbuy = true;
//         int res = stocks(0,2,arr,nextbuy);

//         System.out.println(res);
//     }
    
// }

// import java.util.Arrays;

// public class BuyAndSell4 {
//     public static int stocks(int id,int k,int[] arr,boolean nextbuy,int[][][] dp)
//     {
//         int n = arr.length;
//         if(id==n || k==0) return 0;
//         int profit = 0;
//         int buy = nextbuy? 1:0;

//         if(dp[id][buy][k] != -1) return dp[id][buy][k];

//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, k, arr, false,dp);
//             int p2 = stocks(id+1,k,arr,true,dp);

//             profit = Math.max(p1, p2);
//         }
//         else
//         {
//             int p3 = arr[id] + stocks(id+1, k-1, arr, true,dp);
//             int p4 = stocks(id+1,k,arr,false,dp);

//             profit = Math.max(p3,p4);
//         }

//         return dp[id][buy][k] = profit;
//     }
//     public static void main(String[] args) {
//         int[] arr = {2,4,1};
//         boolean nextbuy = true;
//         int[][][] dp = new int[arr.length+1][2][3];

//         for(int i =0;i<arr.length;i++)
//         {
//             for(int j=0;j<2;j++)
//             {
//                 Arrays.fill(dp[i][j], -1);
//             }
//         }

//         int res = stocks(0,2,arr,nextbuy,dp);

//         System.out.println(res);
//     }
    
// }


public class BuyAndSell4 {
    public static int stocks(int k,int[] arr)
    {
        int[][][] dp = new int[arr.length+1][2][k+1];
        for(int i=arr.length-1;i>=0;i--)
        {
            for(int buy=0;buy<=1;buy++)
            {
                for(int j=1;j<=k;j++)
                {
                    if(buy==0)
                    {
                        int p1 = -arr[i] + dp[i+1][1][j];
                        int p2 = dp[i+1][0][j];
                        dp[i][buy][j] = Math.max(p1, p2);
                    }
                    else
                    {
                        int p3 = arr[i] + dp[i+1][0][j-1];
                        int p4 = dp[i+1][1][j];

                        dp[i][buy][j] = Math.max(p3,p4);
                    }
                }
            }
        }
        return dp[0][0][k];
    }
    public static void main(String[] args) {
        int[] arr = {2,4,1};

        int res = stocks(2,arr);
        System.out.println(res);
    }
    
}


