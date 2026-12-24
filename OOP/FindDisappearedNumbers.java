import java.util.ArrayList;
import java.util.List;

class FindDisappearedNumbers {
    static List<Integer> findDisappeared(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] > 0) {
                nums[idx] = -nums[idx];
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                res.add(i + 1);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findDisappeared(new int[]{4, 3, 2, 7, 8, 2, 3, 1}));
    }
}
