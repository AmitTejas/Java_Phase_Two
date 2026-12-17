import java.util.*;
public class recursion2{
    public static void main(String[] args){
        int[] a={4,8,2,9};
        int[] b={2,5,2,2};
        print(a,a.length-1);
        System.out.println();
        int n=count(b,b.length-1,2);
        System.out.println(n);
        int[] c={2,4,3,2,4,1,4,22};
        int n1=searchrecursive(c,3);
        System.out.println();
        System.out.println(n1);
    }
    static void print(int[] a,int i){
        if(i<0) return;
        System.out.println(a[i]+" ");
        print(a,i-1);
    }
    static int count(int[] a,int i,int target){
        if(i==a.length) return 0;
        int found=0;
        if(a[i]==target) found=1;
        return found+count(a,i+1,target);
    }

    static int searchrecursive(int[] arr, int target) {
        if (arr.length == 0)
            return -1;
        if (arr[0] == target)
            return 0;
        int result = searchrecursive(
            Arrays.copyOfRange(arr, 1, arr.length), target
        );
        return result == -1 ? -1 : result + 1;
    }
}