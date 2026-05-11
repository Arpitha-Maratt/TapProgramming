import java.util.Scanner;

public class CelsiusToFahreniet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the celsius");
        int celsius = scanner.nextInt();

        float fahreneit =  (celsius * 9.0f/5)+32;

        System.out.println("The fahreneit is : "+fahreneit);
    }
    
}
