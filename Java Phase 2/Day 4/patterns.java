import java.util.*;
class patterns{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size: ");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>0;i--){
            for(int j=n;j>0;j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>0;i--){
            for(int j=n;j>0;j--){
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print((char)(i+64));
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print((char)(j+64));
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print((char)(i+96));
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print((char)(j+96));
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>=1;i--){
            for(int j=n;j>=i;j--){
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>=1;i--){
            for(int j=n;j>=i;j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println();
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}