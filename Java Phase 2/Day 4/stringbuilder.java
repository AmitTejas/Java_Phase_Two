
public class stringbuilder{
    public static void main(String[] args) {
    
    StringBuilder sb = new StringBuilder("Hello");

    sb.append(" Java");
    sb.append(" World");
    System.out.println(sb);
    System.out.println();

    sb.insert(6,"Java ");
    System.out.println(sb);
    System.out.println();

    sb.delete(5, 10);
    System.out.println(sb);
    System.out.println();

    sb.deleteCharAt(1);
    System.out.println(sb);
    System.out.println();

    sb.replace(6, 10, "World");
    System.out.println(sb);
    System.out.println();

    sb.reverse();
    System.out.println(sb);
    System.out.println();

    sb.setCharAt(0, 'K');
    System.out.println(sb);
    System.out.println();

    System.out.println(sb.charAt(0));
    System.out.println(sb.charAt(2));
    System.err.println();

    System.out.println(sb.length());
    System.out.println();

    System.out.println(sb.capacity());
    System.out.println();

    StringBuilder sb1 = new StringBuilder();
    System.out.println(sb1.capacity());
    sb1.ensureCapacity(50);
    System.out.println(sb1.capacity());
    System.out.println();

    StringBuilder sb2 = new StringBuilder("Hello World");
    sb2.setLength(5);
    System.out.println(sb2);
    System.out.println();

    sb.reverse();
    String result = sb.substring(6);
    System.out.println(result);
    String result1 = sb.substring(0, 5);
    System.out.println(result1);
    System.out.println();

    StringBuilder sb3 = new StringBuilder("Java Programming Java");
    System.out.println(sb3.indexOf("Java"));
    System.out.println(sb3.indexOf("Program"));
    System.out.println(sb3.indexOf("Python"));
    System.out.println();

    System.out.println(sb3.lastIndexOf("Java"));
    System.out.println(sb3.lastIndexOf("a"));
    }
}