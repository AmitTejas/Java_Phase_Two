import java.util.Arrays;
class deepequals{
    public static void main(String[] args){
        int[][] a={{1,2},{3,4}};
        int[][] b={{1,2},{3,4}};
        int[][] c={{1,2},{3,5}};
        System.out.println(Arrays.deepEquals(a,b));
        System.out.println(Arrays.deepEquals(a,c));
    }
}