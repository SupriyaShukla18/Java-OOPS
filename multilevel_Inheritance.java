public class multilevel_Inheritance {
    public static void main(String[] args) {
         CSEEngineeringStudent CSE= new CSEEngineeringStudent();
         CSE.CSElab();
         CSE.lab();
         CSE.attendence();
    }
}
class Studentt{
    void attendence(){
        System.out.println("marked attendence");
    }
}

class EngineeringStudent extends Studentt{
    void lab(){
        System.out.println("lab attended");
    }
}

class CSEEngineeringStudent extends EngineeringStudent{
     void CSElab()
    {
 System.out.println("have done");
    }
}
