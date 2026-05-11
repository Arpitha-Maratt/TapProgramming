import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double pi = 3.142;
        System.out.print("Enthe the radius of the circle: ");
        double radius = sc.nextDouble();

        double areaOfCir = pi * radius * radius;
        System.out.println("The Area of circle is: "+ areaOfCir);
    }
    
}
