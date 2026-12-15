public class Student{
    String name="XYZ";
    int age=21;
    String branch="CSE";
    public static void main(String[] args){
        Student s1=new Student();
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.branch);
        Student s2=new Student();
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.branch);
    }

}