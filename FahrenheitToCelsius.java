import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fah = scanner.nextInt();

        float cel = (fah - 32) * 5.0f/9;
        System.out.printf("%.4f",cel);
    }
}
