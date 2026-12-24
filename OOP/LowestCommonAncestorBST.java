class LowestCommonAncestorBST {
    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    static TreeNode lca(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode cur = root;
        while (cur != null) {
            if (p.val < cur.val && q.val < cur.val) cur = cur.left;
            else if (p.val > cur.val && q.val > cur.val) cur = cur.right;
            else return cur;
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode r = new TreeNode(6);
        r.left = new TreeNode(2); r.right = new TreeNode(8);
        System.out.println(lca(r, r.left, r.right).val);
    }
}
