public class treefunctions {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        walk(root);
        add(root, 2);
        walk(root);
        add(root, 4);
        walk(root);
        treefunctions obj = new treefunctions();
        System.out.println(obj.search(root, 4));
        
        System.out.println(obj.search(null, 3));
    }
    static Node add(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }
        if (val < root.data) {
            root.left = add(root.left, val);
        }
        else if (val > root.data) {
            root.right = add(root.right, val);
        }
        return root;
    }
    static void walk(Node n) {
        if (n == null) return;
        walk(n.left);
        System.out.println(n.data);
        walk(n.right);
    }
    boolean search(Node root, int target){
        if(root!=null){
            if(target==root.data) return true;
            if(target<root.data) return search(root.left,target);
            else if(target>root.data) return search(root.right,target);
            else return false;
        }
        return false;
    }
}