import java.util.Arrays;
class compare{
    public static void main(String[] args){
        int[] a={10,20};
        int[] b={10,30};
        int[] c={10,20};
        int[] d={40,20};
        System.out.println(Arrays.compare(a,b));
        System.out.println(Arrays.compare(a,c));
        System.out.println(Arrays.compare(d,a));
    }
}