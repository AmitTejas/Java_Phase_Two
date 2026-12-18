
public class countnodes{
    public static void main(String[] args){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        countnodes obj = new countnodes();
        System.out.println(obj.count(root));
        System.out.println(obj.countleaf(root));
        System.out.println(obj.sum(root));
        System.out.println(obj.sum3(root));
        obj.sumevenodd(root);
        System.out.println("Even Sum: " + obj.sum1);
        System.out.println("Odd Sum: " + obj.sum2);
        System.out.println(obj.height(root));
        System.out.println(obj.max(root));
        System.out.println(obj.min(root));
        System.out.println(obj.internal(root));
    }
    static class Node{
        int data;
        Node left,right;
        Node(int data){ 
            this.data=data; 
        }
    }
    int temp=0;
    int count(Node node){
        if(node!=null){
            temp++;
            count(node.left);
            count(node.right);
        }
        return temp;
    }

    int countleaf(Node node) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return 1;
        }
        return countleaf(node.left) + countleaf(node.right);
    }

    int sum(Node node){
        if(node==null){
            return 0;
        }
        return node.data+sum(node.left)+sum(node.right);
    }

    int sum3=0;
    int sum3(Node node){
        if(node!=null){
            sum3=sum3+node.data;
            sum3(node.left);
            sum3(node.right);
        }
        return sum3;
    }
    int sum1=0,sum2=0;
    void sumevenodd(Node node){
        if(node==null){
            return;
        }
        if(node.data%2==0){
            sum1+=node.data;
        }
        else{
            sum2+=node.data;
        }
        sumevenodd(node.left);
        sumevenodd(node.right);
    }
    static int height(Node n){
        if(n==null) return 0;
        return 1+Math.max(height(n.left),height(n.right));
    }
    int max(Node node){
        if(node==null) return 0;
        int left = max(node.left);
        int right = max(node.right);
        return Math.max(node.data, Math.max(left, right));
    }
    int min(Node node){
        if(node==null) return 1;
        int left = min(node.left);
        int right = min(node.right);
        return Math.min(node.data, Math.min(left, right));
    }

    static int internal(Node n){
        if(n==null || (n.left==null && n.right==null)) return 0;
        return 1+internal(n.left)+internal(n.right);
    }
}