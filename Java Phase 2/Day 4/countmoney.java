import java.util.*;
class countmoney{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Amount: ");
        int a=in.nextInt();
        System.out.println("500 notes ================> "+a/500); a=a%500;
        System.out.println("200 notes ================> "+a/200); a=a%200;
        System.out.println("100 notes ================> "+a/100); a=a%100;
        System.out.println("50 notes =================> "+a/50); a=a%50;
        System.out.println("20 notes =================> "+a/20); a=a%20;
        System.out.println("10 notes =================> "+a/10); a=a%10;
        System.out.println("5 coins ==================> "+a/5); a=a%5;
        System.out.println("2 coins ==================> "+a/2); a=a%2;
        System.out.println("1 coins ==================> "+a/1); 
    }
}