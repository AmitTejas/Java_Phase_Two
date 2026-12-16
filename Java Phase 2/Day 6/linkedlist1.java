import java.util.*;

public class linkedlist1{
    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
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
    public static void main(String[] args){
        Node head=build(2,4,6,8,10,1,3,5,7,9);
        Node curr=head;
        int sum=0;
        while(curr!=null){
            sum=sum+curr.val;
            curr=curr.next;
        }
        System.out.println("Summation of Node elements is: "+sum);
        int prod=1;
        curr=head;
        while(curr!=null){
            prod=prod*curr.val;
            curr=curr.next;
        }
        System.out.println("Product of Node elements is: "+prod);
        
        curr=head;
        int evencount=0,oddcount=0;
        while(curr!=null){
            if(curr.val%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }
            curr=curr.next;
        }
        System.out.println("Count of Even Numbers: "+evencount);
        System.out.println("Count of Odd numbers: "+oddcount);

        curr=head;
        int max=curr.val;
        while(curr!=null){
            if(max<curr.val){
                max=curr.val;
            }
            curr=curr.next;
        }
        System.out.println("Maximum value: "+max);

        curr=head;
        int min=curr.val;
        while(curr!=null){
            if(min>curr.val){
                min=curr.val;
            }
            curr=curr.next;
        }
        System.out.println("Minimum value: "+min);

        Node prev=null;
        curr=head;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
        display(head);

        curr=head;
        Node slow=head;
        Node fast=head;
        int count=0;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            count++;
        }
        System.out.println("Middle Element for"+count);



        
        Node head1=build(1,2,5,2,52,4);
        Node head2=build(7,3,5,2,5,3,1);
        List mergeTwoSortList(List head1, List head2){
            List temp = new List(-1);
            List head = temp;
            List temp1 = head1;
            List temp2 = head2;
            while(temp1!=null && temp2!=null){
                if(temp1.data < temp2.data){
                    temp.next = temp1;
                    temp = temp.next;
                    temp1 = temp1.next;
                }
                else{
                    temp.next = temp2;
                    temp = temp.next;
                    temp2 = temp2.next;
                }

            }
            if(temp1!=null){
                temp.next = temp1;
            }else if(temp2!=null){
                temp.next = temp2;
            }
            return head.next;
        }

    }
}