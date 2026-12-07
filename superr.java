public class superr {
    public static void main(String[] args) {
        //  CSEStudent eg= new CSEStudent();
        //  eg.name="supriya";
        //  eg.rollNumber=22;
        //  eg.age=22;
        //  eg.college="iit";
  CSEStudent eg= new CSEStudent("supriya",22,23,"iit");
         eg.print();
    }
}

class Studentt{
    String name;
    int rollNumber;
    int age;

    Studentt(String name,int rollNumber,int age){
   this.name=name;
   this.rollNumber=rollNumber;
   this.age=age;
    }
    void print()
    {
        System.out.println(name+ " "+ rollNumber+" "+ age+" ");
    }
}

class CSEStudent extends Studentt{
     String college;
        CSEStudent(String name, int age, int rollNumber,String college)
        {
            super(name ,age,rollNumber);
            this.college=college;
        

        }
     void print(){
        super.print();
        System.out.println(college);
     }
}
