package playground.leetcode;

public class SumOfRootToLeafBinaryNumbers {

    public int sumRootToLeaf(TreeNode root) {
        return sum(root, 0);
    }

    private int sum(TreeNode node, int prev) {
        if (node == null) {
            return prev;
        }
        int left = 0;
        int right = 0;
        if (node.left != null) {
            left = sum(node.left, prev * 2 + node.val);
        }
        if (node.right != null) {
            right = sum(node.right, prev * 2 + node.val);
        }
        if (node.left == null && node.right == null) {
            return prev * 2 + node.val;
        }
        return left + right;
    }

}
