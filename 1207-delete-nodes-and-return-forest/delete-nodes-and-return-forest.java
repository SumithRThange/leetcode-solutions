/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    Set<Integer> todel;
    List<TreeNode> res;
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        todel = new HashSet<>();
        res = new ArrayList<>();
        for(int num : to_delete){
            todel.add(num);
        }
        dfs(root, true);
        return res;
    }

    private TreeNode dfs(TreeNode node, boolean isRoot){
        if(node == null)
        return node;
        boolean deleted = todel.contains(node.val);
        if(isRoot && !deleted){
            res.add(node);
        }
        node.left = dfs(node.left, deleted);
        node.right = dfs(node.right, deleted);
        return deleted ? null : node;
    }
}