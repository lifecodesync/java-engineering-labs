import java.util.Arrays;

class CoinChange {
    static int minCoins(int[] coins, int amount) {
        if (coins == null || amount < 0) {
            throw new IllegalArgumentException("Invalid input");
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int c : coins) {
                if (c <= a) {
                    dp[a] = Math.min(dp[a], dp[a - c] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(minCoins(new int[]{1, 2, 5}, 11)); // 3 (5 + 5 + 1)
        System.out.println(minCoins(new int[]{2}, 3));        // -1
        System.out.println(minCoins(new int[]{1}, 0));        // 0
    }
}
