
import java.util.Scanner;

public class surfaceareaofcuboid {
    public static void main(String[] args) {
        double l,b,h;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter length of cuboid:");
        l = sc.nextDouble();
        System.out.print("enter breadth of cuboid:");
        b = sc.nextDouble();
        System.out.print("enter height of cuboid:");
        h = sc.nextDouble();
        System.out.print("total surface area of cuboid is:");
        System.out.println(2*((l*b) + (b*h) + (h*l)));
        
    }
    
}
