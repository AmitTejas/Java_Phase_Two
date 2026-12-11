import java.util.*;
public class arrayliststring{
    public static void main(String[] args){
        List<String> a = new ArrayList<>();
        a.add("Python");
        a.add("Java");
        a.add("C");
        System.out.println("A :" + a);

        List<String> b = new ArrayList<>();
        b.add("HTML");
        b.add("CSS");
        b.add("Express JS");
        System.out.println("B :" + b);

        a.addAll(b);
        System.out.println("After updating :" + a);

        a.sort(null);
        System.out.println(a);

        System.out.println(a.reversed());
        List<String> res = a.reversed();
        System.out.println(res);
    }
}
