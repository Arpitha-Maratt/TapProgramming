import java.util.Scanner;

public class RemoveLastDigitNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        System.out.println(num/10); // last one
        System.out.println(num/100); // last two
         System.out.println(num/1000); // last three
    }
}
