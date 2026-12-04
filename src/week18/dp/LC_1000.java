package week18.dp;

public class LC_1000 {
	public static  int mergeStones(int[] stones, int k) {

		int n = stones.length;

		// Check if merging is possible
		if ((n - 1) % (k - 1) != 0) {
			return -1;
		}

		// Prefix sum
		int[] prefix = new int[n + 1];

		for (int i = 0; i < n; i++) {
			prefix[i + 1] = prefix[i] + stones[i];
		}

		int[][] dp = new int[n][n];

		// Length of interval
		for (int len = k; len <= n; len++) {

			for (int i = 0; i + len <= n; i++) {

				int j = i + len - 1;

				dp[i][j] = Integer.MAX_VALUE;

				// Try different partitions
				for (int m = i; m < j; m += k - 1) {

					dp[i][j] = Math.min(dp[i][j], dp[i][m] + dp[m + 1][j]);
				}

				// If this interval can become one pile
				if ((len - 1) % (k - 1) == 0) {

					dp[i][j] += prefix[j + 1] - prefix[i];
				}
			}
		}

		return dp[0][n - 1];
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] stones = {3,2,4,1};
        System.out.println(mergeStones(stones,2));
		

	}

}
