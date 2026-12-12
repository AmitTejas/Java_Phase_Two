import java.util.*;
public class arraypattern{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name: ");
        String s=sc.next();
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=arr.length-1;i>=0;i--){
            for(int j=arr.length-1;j>=0;j--){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        
        System.out.println();
        for(int i=arr.length-1;i>=0;i--){
            for(int j=arr.length-1;j>=0;j--){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=arr.length-1;i>=0;i--){
            for(int j=0;j<=i;j++){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=arr.length-1;i>=0;i--){
            for(int j=0;j<=i;j++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        
    }
}