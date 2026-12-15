public class Student2{
    String name;
    int age;
    String branch;
    Student2(String Name,int Age,String Branch){
        name=Name;
        age=Age;
        branch=Branch;
        System.out.println("Student object is created.");
    }
    public static void main(String[] args){
        Student2 s1=new Student2("XYZ",21,"CSE");
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.branch);
        Student2 s2=new Student2("ABC",22,"ECE");
    }
}