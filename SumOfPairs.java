import java.util.Scanner;

public class SumOfPairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int firstNum = sc.nextInt();
        System.out.println("Enter second number: ");
        int secondNum = sc.nextInt();
        System.out.println("Enter third number: ");
        int thirdNum = sc.nextInt();

        System.out.println("The sum Of Pairs are : ");
        int firstSum = firstNum + secondNum;
        int secondSum = secondNum + thirdNum;
        int thirdSum = firstNum + thirdNum;

        System.out.print(firstSum+" "+thirdSum+" "+ secondSum+" ");
        
    }
    
}
