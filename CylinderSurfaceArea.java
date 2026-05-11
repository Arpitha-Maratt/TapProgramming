import java.util.Scanner;

public class CylinderSurfaceArea {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double pi = 3.142;
    int radius = sc.nextInt();
    int height = sc.nextInt();

    double  cylindersurf =2 * pi * radius*(radius+height);
       System.out.printf("%.4f",cylindersurf);
    }
}
