class Solution {
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValid(TreeNode root, long min, long max) {

        // Base case
        if (root == null) {
            return true;
        }

        // Check BST condition
        if (root.val <= min || root.val >= max) {
            return false;
        }

        // Check left and right subtree
        return isValid(root.left, min, root.val) &&
               isValid(root.right, root.val, max);
    }
}