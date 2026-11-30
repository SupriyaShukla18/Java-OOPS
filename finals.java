import java.util.*;
public class finals{
    public static void main(String[] args)
    {
     calls r1=new calls();
     System.out.println(r1.PI);
     //r1.PI=22/7;  cannot be reassingned

    }
    
}

// class calls{
//     //final double PI=3.14;
//     final double PI;
//     calls()
//     {
//         this.PI=3.14;
//     }
// }

class calls{
    static final double PI;
    static{
        PI=3.14;
    }
}