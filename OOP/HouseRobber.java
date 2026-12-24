class HouseRobber {
    static int rob(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        int prev2 = 0;
        int prev1 = 0;
        for (int n : nums) {
            int cur = Math.max(prev1, prev2 + n);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{1, 2, 3, 1}));    // 4
        System.out.println(rob(new int[]{2, 7, 9, 3, 1})); // 12
    }
}
