import java.util.Arrays;
class equals{
    public static void main(String[] args){
        int[] a={10,20,30,40};
        int[] b={10,20,30,40};
        int[] c={10,20,30,50};
        System.out.println(Arrays.equals(a,b));
        System.out.println(Arrays.equals(a,c));
    }
}