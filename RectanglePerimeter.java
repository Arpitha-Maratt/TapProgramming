import java.util.Scanner;

public class RectanglePerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the rectangle: ");
        float length = sc.nextFloat();
        System.out.print("Enter the breadth of the rectangle: ");
        float width = sc.nextFloat();

        float periOfRect = 2*(length+width);
        System.out.println("The area of rectangle is: "+periOfRect);
    
    }
}
