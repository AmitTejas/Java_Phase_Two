class Main{
    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static void main(String[] args){
        Node head=build(10,20,30);
        display(head);
        size(head);
    }
    static Node build(int... values){
        Node head=null,tail=null;
        for(int value: values){
            Node node=new Node(value);
            if(head==null) head=node;
            else{ tail.next=node;}
            tail=node;
        }
        return head;
    }
    static void display(Node head){
        if(head==null){
            System.out.println("empty"); return;
        }
        Node cur=head;
        do { 
            System.out.println(cur.val+" ");
            cur=cur.next;
        } while (cur!=null);
        System.out.println();
    }
    static void size(Node head){
        int count=0;
        if(head==null){
            System.out.println("empty"); return;
        }
        Node cur=head;
        do { 
            count++;
            cur=cur.next;
        } while (cur!=null);
        System.out.println("Size of Linked List: "+count);
    }
}