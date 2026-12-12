// import java.util.*;

// public class abstraction{
//     public static void main(String[] args)
//     {
//     Car Ecar= new ElectricCar();
//     Ecar.start();
//     Ecar.run();
//     Ecar.stop();

//     Car FCar= new fuelCar();
// FCar.start();
//     FCar.run();
//     FCar.stop();


//     }
// }

//  abstract class Car{
//     void start(){
//         System.out.println("car has started");
//     }

//     abstract  void run();
//   abstract void stop();

// }

// class fuelCar extends Car{
//    @Override 
//     void run()
//    {
//     System.out.println("fuelCar is running");
//    }

//    void stop()
//    {
//     System.out.println("fuelCar is stopped now");
//    }
// }

// class ElectricCar extends Car{
//    @Override 
//     void run()
//     {
//         System.out.println("Electric car is running");
//     }

//     void stop()
//     {
//         System.out.println("Electric car is stopped");
//     }
// }