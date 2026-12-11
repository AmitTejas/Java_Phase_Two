import java.util.Arrays;
class arraycopy{
    public static void main(String[] args){
        int[] a={10,20,30,40};
        int[] b={0,0,0,0};
        int[] c={0,0,0,0};
        // int[] d={0,0,0,0};
        System.arraycopy(a,1,b,0,2);
        System.arraycopy(a,1,c,0,3);
        // System.arraycopy(a,1,d,0,4);         OUT OF BOUNDS EXCEPTION
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
    }
}