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
    public int sumNumbers(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> list = new ArrayList<>();
        solve(list, root, sb);
        int ans = 0;
        // System.out.println(list);
        for (String s : list) {
            ans += Integer.parseInt(s);
        }
        return ans;
    }

    public void solve(ArrayList<String> list, TreeNode root, StringBuilder sb) {

        sb.append(root.val);

        if (root.right == null && root.left == null) {
            list.add(sb.toString());
            // System.out.println(sb.toString());
            sb.deleteCharAt(sb.length() - 1);
            return;
        }
        if (root.left != null)
            solve(list, root.left, sb);
        if (root.right != null)
            solve(list, root.right, sb);
        sb.deleteCharAt(sb.length() - 1);
    }
}