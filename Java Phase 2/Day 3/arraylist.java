import java.util.*;
public class arraylist{
    public static void main(String[] args){
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        System.out.println(a.add(30));
        System.out.println(a);
        //ArrayList<String> b = new ArrayList<>();
        //ArrayList<Double> c = new ArrayList<>();
        a.add(0,5);

        System.out.println(a);

        System.out.println(a.get(0));

        System.out.println(a.set(1, 15));
        System.out.println(a);

        System.out.println(a.remove(2));
        System.out.println(a);

        System.out.println(a.remove(Integer.valueOf(15)));
        System.out.println(a);

        System.out.println(a.contains(10));

        System.out.println(a.indexOf(5));
        System.out.println(a.indexOf(10));

        System.out.println(a.lastIndexOf(5));
        System.out.println(a.lastIndexOf(30));

        System.out.println(a.retainAll(Arrays.asList(10)));

        System.out.println(a.size());

        System.out.println(a.isEmpty());

        System.out.println(a.addAll(Arrays.asList(40, 50)));
        System.out.println(a);

        System.out.println(a.removeAll(Arrays.asList(10, 50)));
        System.out.println(a);

        System.out.println(a.retainAll(Arrays.asList(40)));
        System.out.println(a);

        a.add(10);
        a.add(20);
        System.out.println(a);

        Collections.sort(a);
        System.out.println(a);
        Collections.reverse(a);
        System.out.println(a);

        a.clear();
        System.out.println(a);
    }
}
