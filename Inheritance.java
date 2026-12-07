public class Inheritance{
public static void main(String[] args) {
    EngineeringStudent es= new EngineeringStudent();
    es.attendence();
    es.lab();
}
}
//single inheritance.....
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