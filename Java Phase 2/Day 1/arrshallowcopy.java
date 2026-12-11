import java.util.Arrays;
class arrshallowcopy{
    public static void main(String[] args){
        int[][] a={{10,20},{30,40}};
        int[][] b=new int[a.length][];
        a[0][0]=100;
        System.out.println(Arrays.deepToString(a));
        System.out.println(Arrays.deepToString(b));
    }
}