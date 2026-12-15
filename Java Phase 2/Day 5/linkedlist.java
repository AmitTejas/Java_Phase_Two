public class linkedlist{
    public static void main(String[] args){
        Node n1=new Node(10);
        Node n2=new Node(20);
        Node n3=new Node(30);
        Node n4=new Node(40);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        System.out.println(n1.data+"-->"+n2.data+"-->"+n3.data+"-->"+n4.data+"-->"+n4.next);
    }
}