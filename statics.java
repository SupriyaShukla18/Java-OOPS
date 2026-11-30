public class statics{
public static void main(String[] args){
    student s1= new student(23,"supriya",21);
    student s2= new student(22,"sid",33);

  // student.collegeName="iit";
    System.out.println(s1.name+" "+s1.rollno+" "+s1.age+" "+s1.collegeName);
    System.out.println(s2.name+" "+s2.rollno+" "+s2.age+" "+student.collegeName);

}
}
class student{
    int rollno;
    String name;
    int age;
    static  String collegeName;
     student(int rollno, String name,int age)
     {
        this.rollno=rollno;
        this.name=name;
        this.age=age;
        //this.collegeName=collegeName;
     }
     static{
    collegeName="mdu";
}

}

