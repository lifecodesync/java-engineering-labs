import java.util.ArrayList;
import java.util.List;

class CombinationSum {
    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    static void dfs(int[] nums, int idx, int rem, List<Integer> cur, List<List<Integer>> res) {
        if (rem == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (rem < 0) return;
        for (int i = idx; i < nums.length; i++) {
            cur.add(nums[i]);
            dfs(nums, i, rem - nums[i], cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(combinationSum(new int[]{2, 3, 6, 7}, 7));
    }
}
