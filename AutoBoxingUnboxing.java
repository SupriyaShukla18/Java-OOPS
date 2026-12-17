public class AutoBoxingUnboxing {
    public static void main(String[] args) {
        
        // int x= 10;
        // Integer y=x;//autoboxing
        // Integer z= Integer.valueOf(y);
        // System.out.println(x);
        // System.out.println(y);
        // System.out.println(z);


        // //unboxing
        // Integer a=30;
        // int b= a.intValue();

        // System.out.println(a);
        // System.out.println(b);

        // int x=10;
        // int y=10;
        // System.out.println(x==y);//true

    Integer a=10;
    Integer b=10;
    System.out.println(a==b);//true

    Integer x=200;
    Integer y =200;
    System.out.println(x==y);//false

    //for making it true

    System.out.println(x.intValue()==y.intValue());//true

    System.out.println(x.equals(y));//true
    }
    
}
