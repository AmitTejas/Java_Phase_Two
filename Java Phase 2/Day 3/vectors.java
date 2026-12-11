import java.util.*;
public class vectors{
    public static void main(String[] args){
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(200);
        System.out.println(a.add(30));
        System.out.println(a);

        a.add(2,40);
        System.out.println(a);

        System.out.println(a.get(2));

        a.set(3,50);
        System.out.println(a);

        a.remove(1);
        System.out.println(a);
        a.remove(Integer.valueOf(40));
        System.out.println(a);

        System.out.println(a.contains(20));

        System.out.println(a.indexOf(50));

        System.out.println(a.lastIndexOf(50));

        System.out.println(a.size());

        System.out.println(a.isEmpty());

        a.clear();
        System.out.println(a);

    }
}
