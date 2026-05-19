
import java.util.Scanner;

public class volumeofsphere {
    public static void main(String[] args) {
        double r;
        Scanner Sc = new Scanner(System.in);
        System.out.print("enter radius:");
        r = Sc.nextDouble();
        System.out.print("volume of sphere is :");
        System.err.print((4/3)*3.14*r*r*r);
    }
    
}
