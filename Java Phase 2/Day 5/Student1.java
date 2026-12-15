public class Student1{
    String name;
    int age;
    String branch;
    public static void main(String[] args){
        Student1 s1=new Student1();
        s1.name="Amit";
        s1.age=20;
        s1.branch="CSE";
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.branch);
        Student1 s2=new Student1();
        s2.name="Tejas";
        s2.age=20;
        s2.branch="CSE";
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.branch);
    }

}