import java.util.*;
class finalamount{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter 500:");
        int fivehundred=in.nextInt();
        System.out.println("Enter 200:");
        int twohundred=in.nextInt();
        System.out.println("Enter 100:");
        int hundred=in.nextInt();
        System.out.println("Enter 50:");
        int fifty=in.nextInt();
        System.out.println("Enter 20:");
        int twenty=in.nextInt();
        System.out.println("Enter 10:");
        int ten=in.nextInt();
        System.out.println("Enter 5:");
        int five=in.nextInt();
        System.out.println("Enter 2:");
        int two=in.nextInt();
        System.out.println("Enter 1:");
        int one=in.nextInt();
        System.out.println("Total Amount: "+((fivehundred*500)+(twohundred*200)+(hundred*100)+(fifty*50)+(twenty*20)+(ten*10)+(five*5)+(two*2)+one));
    }
}