import java.util.HashSet;

class ContainsDuplicate {
    static boolean hasDuplicate(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        HashSet<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasDuplicate(new int[]{1, 2, 3, 1})); // true
        System.out.println(hasDuplicate(new int[]{1, 2, 3, 4})); // false
        System.out.println(hasDuplicate(new int[]{}));           // false
    }
}
