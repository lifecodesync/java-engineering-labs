import java.util.Arrays;

class MoveZeroes {
    static void moveZeroes(int[] nums) {
        int insert = 0;
        for (int n : nums) {
            if (n != 0) {
                nums[insert++] = n;
            }
        }
        while (insert < nums.length) {
            nums[insert++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        moveZeroes(a);
        System.out.println(Arrays.toString(a));
    }
}
