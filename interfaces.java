public class interfaces {
    public static void main(String[] args)    
    {
        Car ecar= new ElectricCar();
        ecar.start();
        ecar.acc();
        ecar.brake();
        Car fcar= new fuelCar();
        fcar.start();;
        fcar.acc();
        fcar.brake();

    }
}

interface Car{
    void start();
    void acc();
    void brake();

}

class fuelCar implements Car{
    @Override
    public void start(){
        System.out.println("FuelCar has started");
    }

    @Override
    public void acc(){
        System.out.println("Fuelcar is running");
    }
    @Override 
    public void brake(){
        System.out.println("Fuelcar is stopped now");
    }
}

class ElectricCar implements Car{
    @Override
    public void start(){
        System.out.println("ElectricCar has started");
    }

    @Override
    public void acc(){
System.out.println("ElectricCar is runing");
    }
    @Override 
    public void brake(){
        System.out.println("ElectricCar has stopped");
    }
}