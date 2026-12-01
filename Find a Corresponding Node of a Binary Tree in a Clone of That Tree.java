/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        // Base case: if we reach a null node, return null
        if (original == null) {
            return null;
        }
        
        // Check if the current node in original is the target reference
        if (original == target) {
            return cloned;
        }
        
        // Recursively search the left subtree
        TreeNode leftResult = getTargetCopy(original.left, cloned.left, target);
        if (leftResult != null) {
            return leftResult;
        }
        
        // Otherwise, search the right subtree
        return getTargetCopy(original.right, cloned.right, target);
    }
}
