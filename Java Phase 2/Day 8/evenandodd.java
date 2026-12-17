import java.util.*;
public class evenandodd{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Integer Number: ");
        int num=sc.nextInt();
        even(num);
        System.out.println();
        odd(num);
        sc.close();
    }
    static void even(int n){
        if(n<=0){
            return;
        }
        even(n-1);
        if(n%2==0){
        System.out.println(n);
        }
    }

    static void odd(int n){
        if(n<=0){
            return;
        }
        odd(n-1);
        if(n%2!=0){
        System.out.println(n);
        }
    }
}