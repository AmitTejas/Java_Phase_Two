import java.util.*;
public class factorial{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Integer Number: ");
        int num=sc.nextInt();
        int fact1=factorial1(num);
        System.out.println("Factorial: "+fact1);
        int fact2=factorial2(num);
        System.out.println("Factorial: "+fact2);
    }
    static int factorial1(int n){
        if(n==1){
            return 1;
        }
        return n*factorial1(n-1);
    }
    static int product=1;
    static int factorial2(int n){
        if(n>=1){
            product*=n;
            factorial2(n-1);
        }
        return product;
    }
}