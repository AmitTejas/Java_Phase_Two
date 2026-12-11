import java.util.Arrays;
class mismatch{
    public static void main(String[] args){
        int[] a={10,20,30};
        int[] b={10,99,30};
        int[] c={10,99,30};
        int[] d={5,99,30};
        System.out.println(Arrays.mismatch(a,b));
        System.out.println(Arrays.mismatch(b,c));
        System.out.println(Arrays.mismatch(d,a));
    }
}