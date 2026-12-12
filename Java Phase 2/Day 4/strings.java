import java.util.*;

public class strings{
    public static void main(String[] args) {
        
    String s1=new String("Java");
    StringBuffer s2=new StringBuffer("Python");
    StringBuilder s3=new StringBuilder("SQL");
    System.out.println("S1: "+s1);
    System.out.println("S2: "+s2);
    System.out.println("S3: "+s3);
    s1="Java Program";
    System.out.println(s1);
    
    String a="Java";
    String b=a;
    System.out.println("Before Modification: ");
    System.out.println(a);
    System.out.println(b);
    a=a.concat(" Lab");
    System.out.println("After Modification: ");
    System.out.println(a);
    System.out.println(b);

    System.out.println();

    String s=String.join("-","red","blue","green");
    System.out.println(s);

    System.out.println();
    int number=123;
    String s4=String.valueOf(number);
    System.out.println(s4);

    System.out.println(a.repeat(4));
    System.out.println();

    System.out.println(a.toCharArray());
    System.out.println();

    String s5=" ";
    System.out.println(s5.isBlank());
    System.out.println(s1.isBlank());
    System.out.println();
    
    String s6="";
    System.out.println(s6.isEmpty());
    System.out.println(s5.isEmpty());
    System.out.println(s1.isEmpty());
    System.out.println();

    String s7="red,blue,green";
    String[] res=s7.split(",");
    char[] out=s7.toCharArray();
    System.out.println(Arrays.toString(res));
    System.out.println(Arrays.toString(out));
    System.out.println();

    String s8="a1b2c3";
    System.out.println(s8);
    System.out.println(s8.replaceAll("[0-9]",""));
    System.out.println();

    String s9="banana";
    System.out.println(s9.replace("a","o"));
    System.out.println();

    String s10="     Java  ";
    System.out.println(s10.strip());
    System.out.println();

    String s11="       Ja       va        ";
    System.out.println(s11.strip());
    System.out.println(s11.trim());
    System.out.println();

    System.out.println(s10.length());
    System.out.println();

    String s12="Java Program";
    System.out.println(s12.charAt(0));
    System.out.println(s12.charAt(8));
    System.out.println();

    System.out.println(s12.substring(6));

    System.out.println(s12.substring(0, 5));
    System.out.println(s12.substring(6, 10));
    System.out.println();

    String s13 = "Java";
    String s14 = "Java";
    String s15 = "java";
    System.out.println(s13.equals(s14));
    System.out.println(s14.equals(s15));

    System.out.println(s14.equalsIgnoreCase(s15));

    System.out.println();

    String s16 = "Java";
    String s17 = "Python";
    String s18 = "Java";

    System.out.println(s16.compareTo(s17));
    System.out.println(s17.compareTo(s16));
    System.out.println(s16.compareTo(s18));
    System.out.println();

    String s19 = "Hello Java World";
    System.out.println(s19.contains("Java"));
    System.out.println(s19.contains("Python"));
    System.out.println();

    System.out.println(s19.indexOf('a'));
    System.out.println(s19.indexOf("Java"));
    System.out.println(s19.indexOf('z'));
    System.out.println();

    String s20 = "Java Programming Java";
    System.out.println(s20.lastIndexOf('a'));
    System.out.println(s20.lastIndexOf("Java"));
    System.out.println();

    System.out.println(s20.startsWith("Hello"));
    System.out.println(s20.startsWith("Java"));

    String s21 = "Hello Java";

    System.out.println(s21.endsWith("Java"));
    System.out.println(s21.endsWith("Hello"));
    System.out.println();

    String s22 = "hello java";
    System.out.println(s22.toUpperCase());
    System.out.println();

    String s23="HELLO Java";
    System.out.println(s23.toLowerCase());
    }
}