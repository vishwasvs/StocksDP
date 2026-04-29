// public class BuyAndSell2 {

//     public static int stocks(int id, int[] arr,boolean nextbuy)
//     {
//             int profit;


//         if(id == arr.length) return 0;

//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1, arr,false);
//             int p2 = stocks(id+1, arr, true);
//             profit = Math.max(p1,p2);
//         }
//         else
//         {
//             int p3 = arr[id] + stocks(id+1, arr, true);
//             int p4 = stocks(id+1,arr,false);
//             profit = Math.max(p3,p4);
//         }

//         return profit;
//     }
//     public static void main(String[] args) {
//         int[] arr = {7,1,5,3,6,4};
//        int profit =  stocks(0,arr,true);
//        System.out.println(profit);
//     }  
// }

import java.util.*;


public class BuyAndSell2 {

    public static int stocks(int id, int[] arr,boolean nextbuy,int[][] dp)
    {
        int profit;

        int buy = nextbuy? 1:0;

        if(id == arr.length) return 0;


        if(dp[id][buy]!= -1) return dp[id][buy];

        if(nextbuy)
        {
            int p1 = -arr[id] + stocks(id+1, arr,false,dp);
            int p2 = stocks(id+1, arr, true,dp);
            profit = Math.max(p1,p2);
        }
        else
        {
            int p3 = arr[id] + stocks(id+1, arr, true,dp);
            int p4 = stocks(id+1,arr,false,dp);
            profit = Math.max(p3,p4);
        }

        return dp[0][1];
    }
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        int[][] dp = new int[arr.length+1][2];
       for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
       int profit =  stocks(0,arr,true,dp);
       System.out.println(profit);
    }  
}