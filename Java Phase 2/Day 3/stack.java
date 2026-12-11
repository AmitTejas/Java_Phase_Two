import java.util.*;
public class stack{
    public static void main(String[] args){
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        a.push(30);
        System.out.println(a);

        System.out.println(a.contains(30));

        a.pop();
        System.out.println(a);

        System.out.println(a.peek());
        
        System.out.println(a.empty());
        System.out.println(a);

        System.out.println(a.search(20));

        System.out.println(a.size());

        System.out.println(a.isEmpty());

        a.clear();
        System.out.println(a);


    }
}
