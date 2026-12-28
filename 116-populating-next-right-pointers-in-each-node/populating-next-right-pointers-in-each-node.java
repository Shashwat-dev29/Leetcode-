/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
          if (root == null) {
            return null;
        }
        Queue<Node> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty())
        {
          int size=q.size();
          for(int x=0;x<size;x++)
          {
             Node current = q.poll();
             if (x < size - 1) {
                    current.next = q.peek();
                }
                
                // Add children for the next level
                if (current.left != null) {
                    q.offer(current.left);
                }
                if (current.right != null) {
                    q.offer(current.right);
                }
          }
        }
         return root;
    }

}