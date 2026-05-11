import java.util.Scanner;

public class SmallestNumberOfThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

        int smallest1 = (num1 < num2) ? num1 : num2;
        int smallest2 = (num2 < num3) ? num2 : num3;

        int finalSmallest= smallest1 < smallest2 ? smallest1 : smallest2;

        System.out.println(finalSmallest);
}
}
