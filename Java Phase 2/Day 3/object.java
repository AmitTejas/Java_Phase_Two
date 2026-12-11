import java.util.*;
public class object{
    public static void main(String[] args){
        int[] a={10,99,35};
        double[] b={10.0,99.0,30.7};
        char[] c={'a','b','c','d','e'};
        Object[] d={a,b,c};
        System.out.println(Arrays.toString(d));

        // Wrapper class
        Integer n=new Integer(10);
        System.out.println(n);

        Float f=new Float(10.5);
        System.out.println(f);
    }
}