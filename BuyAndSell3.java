// public class BuyAndSell3 {

//     public static int stocks(int id,boolean nextbuy,int mt,int[] arr)
//     {
//         int n = arr.length;
//         if(id == n || mt == 0) return 0;
//         int profit = 0;

//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1,false,mt,arr);
//             int p2 = stocks(id+1, true, mt, arr);

//             profit = Math.max(p1, p2);
//         }
//         else
//         { 
//             int p3 = arr[id] + stocks(id+1, true, mt-1, arr);
//             int p4 = stocks(id+1, false, mt, arr);

//             profit = Math.max(p3,p4);
//         }

//         return profit;
//     }

//     public static void main(String[] args) {
//         int[] arr = {3,3,5,0,0,3,1,4};
//         boolean nextbuy = true;
//         int res = stocks(0,nextbuy,2,arr);
//         System.out.println(res);
//     }
    
// }

// import java.util.Arrays;

// public class BuyAndSell3 {

//     public static int stocks(int id,boolean nextbuy,int mt,int[] arr,int[][][] dp)
//     {
//         int n = arr.length;
//         if(id == n || mt == 0) return 0;
//         int profit = 0;

//         int buy = nextbuy? 1:0;

//         if(dp[id][buy][mt]!= -1) return dp[id][buy][mt];


//         if(nextbuy)
//         {
//             int p1 = -arr[id] + stocks(id+1,false,mt,arr,dp);
//             int p2 = stocks(id+1, true, mt, arr,dp);


//             profit = Math.max(p1, p2);
//         }
//         else
//         { 
//             int p3 = arr[id] + stocks(id+1, true, mt-1, arr,dp);
//             int p4 = stocks(id+1, false, mt, arr,dp);

//             profit = Math.max(p3,p4);
//         }

//         return dp[id][buy][mt] =  profit;
//     }

//     public static void main(String[] args) {
//         int[] arr = {3,3,5,0,0,3,1,4};
//         int[][][] dp = new int[arr.length+1][2][3];

//         for (int i = 0; i < arr.length+1; i++) {
//             for (int j = 0; j < 2; j++) {
//                 Arrays.fill(dp[i][j], -1);
//             }
//         }

//         boolean nextbuy = true;
//         int res = stocks(0,nextbuy,2,arr,dp);
//         System.out.println(res);
//     }
    
// }


public class BuyAndSell3 {

    public static int stocks(int[] arr)
    {
        int[][][] dp = new int[arr.length+1][2][3];

        for(int i=arr.length-1;i>=0;i--)
        {
            for(int buy=0;buy<=1;buy++)
            {
                for(int mt=1;mt<=2;mt++)
                {
                    if(buy==0)
                    {
                        int p1 = -arr[i] + dp[i+1][1][mt];
                        int p2 = dp[i+1][0][mt];

                        dp[i][buy][mt] = Math.max(p1, p2);
                    }
                    else
                    { 
                        int p3 = arr[i] + dp[i+1][0][mt-1];
                        int p4 = dp[i+1][1][mt];

                        dp[i][buy][mt] = Math.max(p3,p4);
                    }
                }

            }
        }
        return dp[0][0][2];
    }

    public static void main(String[] args) {
        int[] arr = {3,3,5,0,0,3,1,4};
        int res = stocks(arr);
        System.out.println(res);
    }
    
}
