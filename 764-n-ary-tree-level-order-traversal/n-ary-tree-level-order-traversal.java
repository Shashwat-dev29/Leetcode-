/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    List<List<Integer>>list=new ArrayList<>();
    public List<List<Integer>> levelOrder(Node root) {
        traverse(root,0);
        return list; 
    }
    private void traverse(Node root,int level)
    {
        if(root==null)
        {
            return;
        }
        if(level>=list.size())
        {
            List<Integer>l1=new ArrayList<>();
            l1.add(root.val);
            list.add(l1);
        }
        else
        {
            list.get(level).add(root.val);
        }
        for(int x=0;x<root.children.size();x++)
        {
            traverse(root.children.get(x),level+1);
        }
    }
}