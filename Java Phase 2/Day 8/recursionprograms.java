import java.util.*;
public class recursionprograms{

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

    static void even1(int n) {
    if (n < 1)
        return;
    if (n % 2 == 0)
        System.out.print(n+" ");
    even1(n - 1);
    }

    static void odd1(int n) {
    if (n < 1)
        return;
    if (n % 2 != 0)
        System.out.print(n + " ");
    odd1(n - 1);
}

    static void table(int n, int i) {
        if (i > 10)
            return;
        System.out.println(n + " x " + i + " = " + (n * i));
        table(n, i + 1);
    }

    static void reversetable(int n, int i) {
        if (i < 1)
            return;
        System.out.println(n + " x " + i + " = " + (n * i));
        reversetable(n, i - 1);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Integer Number: ");
        int num=sc.nextInt();
        even(num);
        System.out.println();
        odd(num);
        System.out.println();
        even1(10);
        System.out.println();
        odd1(10);
        System.out.println();
        table(10,1);
        System.out.println();
        reversetable(10,10);
    }

}
// even numbers from 1 to n
// odd numbers from 1 to n
// multiplication table of n
// reversed multiplication table of n
// reverse a number with recursion
// check whether integer is palindrome or not
// check whether integer is prime palinfrome or not