import java.util.Scanner;

public class CircleCircumference {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    double pi = 3.142;
    int radius= sc.nextInt();
    double circleCircum = 2 * pi * radius;
    System.out.printf("%.4f",circleCircum);
    }
}
