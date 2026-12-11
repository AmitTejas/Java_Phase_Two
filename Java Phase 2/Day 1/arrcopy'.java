import java.util.Arrays;
class arrcopy{
    public static void main(String[] args){
        int[] a={10,20,30};
        int[] b=a;
        a[0]=100;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}