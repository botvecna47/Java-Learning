import java.util.*;

public class DynamicProgrammingDemo {
    // Coin change: minimum coins to make amount, -1 if impossible
    static int minCoins(int[] coins, int amount){
        int INF = 1_000_000_000;
        int[] dp = new int[amount+1];
        Arrays.fill(dp, INF); dp[0]=0;
        for(int a=1;a<=amount;a++){
            for(int c: coins){
                if(a-c>=0 && dp[a-c]!=INF){ dp[a]=Math.min(dp[a], dp[a-c]+1); }
            }
        }
        return dp[amount]==INF ? -1 : dp[amount];
    }
    public static void main(String[] args){
        int[] coins = {1,2,5};
        System.out.println("minCoins(11)=" + minCoins(coins, 11)); // 3: 5+5+1
    }
}
