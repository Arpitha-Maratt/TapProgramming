import java.util.Scanner;

public class AddTwoNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int firstNum = sc.nextInt();
         System.out.print("Enter the second number: ");
        int secondNum = sc.nextInt();

        int sum = firstNum + secondNum ;
        System.out.println("The sum of two number is: "+sum);
    }
}