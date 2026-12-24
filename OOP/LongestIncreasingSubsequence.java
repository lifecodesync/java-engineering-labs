import java.util.Arrays;

class LongestIncreasingSubsequence {
    static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int n : nums) {
            int pos = Arrays.binarySearch(tails, 0, size, n);
            if (pos < 0) pos = -(pos + 1);
            tails[pos] = n;
            if (pos == size) size++;
        }
        return size;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }
}
