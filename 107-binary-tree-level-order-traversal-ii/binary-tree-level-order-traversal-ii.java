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
    List<List<Integer>>list=new ArrayList<>();
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        traverse(root,0);
        return list;
    }
    private void traverse(TreeNode root,int level)
    {
      if(root==null)
      {
        return;
      }
      
      if(list.size()<=level)
      {
        List<Integer>l1=new ArrayList<>();
        l1.add(root.val);
        list.add(0,l1);
      }
      else
      {
        list.get(list.size()-1-level).add(root.val);
      }
      
      traverse(root.left,level+1);
      traverse(root.right,level+1);
    }
}