import java.util.ArrayDeque;
import java.util.Deque;

class KthSmallestInBST {
    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        throw new IllegalArgumentException("k out of range");
    }

    public static void main(String[] args) {
        TreeNode r = new TreeNode(3); r.left = new TreeNode(1); r.right = new TreeNode(4);
        r.left.right = new TreeNode(2);
        System.out.println(kthSmallest(r, 2));
    }
}
