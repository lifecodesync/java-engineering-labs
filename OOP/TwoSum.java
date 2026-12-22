import java.util.Arrays;
import java.util.HashMap;

class TwoSum {
    static int[] twoSum(long[] amount, long target) {
        if (amount == null || amount.length < 2) {
            throw new IllegalArgumentException("Cannot be null or less than two elements");
        }

        HashMap<Long, Integer> seen = new HashMap<>();
        for (int i = 0; i < amount.length; i++) {
            long need = target - amount[i];
            if (seen.containsKey(need)) {
                return new int[]{ seen.get(need), i };
            }
            seen.put(amount[i], i);
        }
        return new int[]{ -1, -1 };
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new long[]{10L, 20L, 30L, 70L}, 50L)));
        System.out.println(Arrays.toString(twoSum(new long[]{10L, 20L, 30L, 70L}, 999L)));
    }
}