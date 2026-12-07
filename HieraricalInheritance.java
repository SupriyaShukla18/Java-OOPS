public class HieraricalInheritance {
    public static void main(String[] args) {
         Dog d=new Dog();
         d.run();
         d.legs();

         tiger t= new tiger();
         t.eat();
         t.belongs();

    }
}
class Animal{
    void eat(){
        System.out.println("eaten");
    }
    void run(){
        System.out.println("running....");
    }
}

class Dog extends Animal{
    void legs(){
        System.out.println("dogs has four legs");
    }
}

class tiger extends Animal{
    void belongs(){
        System.out.println("tigers belong to cat family");
    }
}