
import java.util.*;
public class stack2{
    static int[] stack=new int[5];
    static int counter=0;
    static void push(int value){
        if(counter<stack.length){
        stack[counter]=value;
        counter++;
        }
        else{
            System.out.println("Stack Overflow....!");
        }
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(stack));
        push(10);
        System.out.println(Arrays.toString(stack));
        push(20);
        System.out.println(Arrays.toString(stack));
        push(30);
        System.out.println(Arrays.toString(stack));
        push(45);
        push(55);
        System.out.println(Arrays.toString(stack));
        push(53);
        System.out.println(Arrays.toString(stack));
    }
}
