import java.util.*;
public class Encapsulation{
    public static void main(String[] args) {

        //BankAccount
         BankAccount ba= new BankAccount();
         ba.deposit(800);
       ba.withdraw(300);
        System.out.println(ba.getBalance());

     //Student

     Stu s=new Stu("Supriya",22,22,"MDU");
     s.setName("supriya");
   s.setRoll(44);
     System.out.println(s.getName());
   System.out.println(s.getrollNumber());




    }  
}

class BankAccount{
    private double balance;

    public void deposit(double money)
    {
      balance += money;
    }

    public void withdraw(double money)
    {
        balance -= money;
    }
//getter method
    public double getBalance()
    {
        return balance;
    }

}

class Stu{
    private String name;
    private int rollNumber;
    private int age ;
    private String college;

    Stu(String name,int rollNumber,int age,String college)
    {
        this.name=name;
        this.rollNumber=rollNumber;
        this.age =age;
        this.college=college;

    }

    //getter & setter
    public String getName()
    {
      return name;   
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public void setRoll(int rollNumber)
    {
        this.rollNumber=rollNumber;
    }
    public int getrollNumber()
    {
 return rollNumber;
    }
}