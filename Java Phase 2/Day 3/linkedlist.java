import java.util.*;
public class linkedlist{
    public static void main(String[] args){
        List<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        System.out.println(a.add(30));
        System.out.println(a);

        a.add(1,50);
        System.out.println(a);

        System.out.println(a.get(2));

        a.set(2,100);
        System.out.println(a);

        a.addFirst(100);
        System.out.println(a);

        a.addLast(50);
        System.out.println(a);

        

        System.out.println(a.lastIndexOf(100));

        System.out.println(a.size());

        System.out.println(a.isEmpty());

        a.clear();
        System.out.println(a);
    }
}
