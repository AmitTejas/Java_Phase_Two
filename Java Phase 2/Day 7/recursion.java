public class recursion{
    static int count=0;
    static void printnum(int n){
        if(n>0){
            count++;
            System.out.println("Method executed -----"+count);
            System.out.println(n);
            printnum(n-1);
        }
    }
    static int count1=1;
    // void recursive (1-n) true(call method)
    static void method(int n){
        System.out.println(count1);
        count1++;
        if(count1<=n){
            method(n);
        }
    }
    // void recursive (1-n) false(call method)
    static int count2=1;
    static void method1(int n){
        System.out.println(count2);
        count2++;
        if(count2>n){
            return;
        }
        method1(n);
    }
    // int recursive (1-n) true(call method)
    static int count3=1;
    static int method2(int n){
        System.out.println(count3);
        count3++;
        if(count3<=n){
            method2(n);
        }
        return 0;
    }
    // int recursive (1-n) false(call method)
    static int count4=1;
    static int method3(int n){
        System.out.println(count4);
        count4++;
        if(count4>n){
            return 0;
        }
        return method3(n);
    }
    public static void main(String[] args){
        recursion.printnum(10);
        System.out.println();
        method(10);
        System.out.println();
        method1(10);
        System.out.println();
        method2(10);
        System.out.println();
        method3(10);
    }
}