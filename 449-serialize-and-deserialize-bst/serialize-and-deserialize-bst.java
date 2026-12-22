/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    StringBuilder s=new StringBuilder();
    public String serialize(TreeNode root) {
        serialize1(root);
        return s.toString();
    }
    private void serialize1(TreeNode root)
    {
        if(root==null)
        {
            s.append("#,");
            return;
        }
        s.append(root.val).append(",");
        serialize1(root.left);
        serialize1(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
          String[] nodes = data.split(",");
        int[] index = new int[1]; // Mutable index tracker across recursive calls
        return buildTree(nodes, index);
    }

    private TreeNode buildTree(String[] nodes, int[] index) {
        String val = nodes[index[0]++];
        if (val.equals("#")) {
            return null;
        }
        
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = buildTree(nodes, index);
        node.right = buildTree(nodes, index);
        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;