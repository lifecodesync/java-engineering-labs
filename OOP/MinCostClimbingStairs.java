class MinCostClimbingStairs {
    static int minCost(int[] cost) {
        int prev2 = 0, prev1 = 0;
        for (int i = 2; i <= cost.length; i++) {
            int cur = Math.min(prev1 + cost[i - 1], prev2 + cost[i - 2]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new int[]{10, 15, 20}));
        System.out.println(minCost(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
    }
}
