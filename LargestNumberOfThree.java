import java.util.Scanner;

public class LargestNumberOfThree {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

        int largest1 = (num1 > num2) ? num1 : num2;
        int largest2 = (num2 > num3) ? num2 : num3;

        int finalLargest = largest1 > largest2 ? largest1 : largest2;

        System.out.println(finalLargest);
    }
}
