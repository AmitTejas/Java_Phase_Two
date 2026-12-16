import java.util.Arrays;

public class stack{
    static int[] stack=new int[100];
    public static void main(String[] args){
        System.out.println(Arrays.toString(stack));
        stack[0]=10;
        System.out.println(Arrays.toString(stack));
        stack[1]=15;
        System.out.println(Arrays.toString(stack));

    }
}