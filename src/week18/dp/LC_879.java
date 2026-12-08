package week18.dp;

public class LC_879 {

 public static int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int MOD = 1_000_000_007;
        int m = group.length;
        int[][][] dp = new int[m+1][n+1][minProfit+1];
        for(int j=0;j<=n;j++) {
        	dp[0][j][0]=1;
        }
        for(int i=1;i<=m;i++) {
        	int p = group[i-1];
        	int e = profit[i-1];
        	for(int j=0;j<=n;j++) {
        		for(int k=0;k<=minProfit;k++) {
        			dp[i][j][k] = dp[i-1][j][k];
        			if(j>=p) {
        				int prevProfit = Math.max(0, k-e);
        				dp[i][j][k] = (dp[i][j][k]+dp[i-1][j-p][prevProfit])%MOD;
        			}
        		}
        	}
        }
        return dp[m][n][minProfit];
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int minProfit = 3;
		int[] group = new int[]{2, 2};
		int[] profit = new int[]{2, 3};
		System.out.println(profitableSchemes(n, minProfit, group, profit));

	}

}
