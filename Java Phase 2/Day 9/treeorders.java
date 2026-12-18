public class treeorders{
    static class Node{
        int data;
        Node left,right;
        Node(int data){ this.data=data; }
    }
    public static void main(String[] args){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        treeorders obj = new treeorders();
        obj.inorder(root);
        System.out.println();
        obj.preorder(root);
        System.out.println();
        obj.postorder(root);
        System.out.println();
        obj.levelorder(root);
    }
    void inorder(Node head){
        if(head==null) return;
        inorder(head.left);
        System.out.print(head.data+" ");
        inorder(head.right);
    }
    void preorder(Node head){
        if(head==null) return;
        System.out.print(head.data+" ");
        preorder(head.left);
        preorder(head.right);
    }
    void postorder(Node head){
        if(head==null) return;
        postorder(head.left);
        postorder(head.right);
        System.out.print(head.data+" ");
    }
    void levelorder(Node node){
        int height=1;
        if(node!=null){
            height++;
            if(node.left!=null || node.right!=null){
                height++;
                levelorder(node.left);
                levelorder(node.right);
                System.out.println("height ="+height);
            }
        }
    }
}