class MaxConsecutiveOnesIII {
    static int longestOnes(int[] nums, int k) {
        int l = 0, zeroes = 0, best = 0;
        for (int r = 0; r < nums.length; r++) {
            if (nums[r] == 0) zeroes++;
            while (zeroes > k) {
                if (nums[l++] == 0) zeroes--;
            }
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestOnes(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2));
    }
}
