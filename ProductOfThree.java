import java.util.Scanner;

public class ProductOfThree {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);
    int firstNum = scanner.nextInt();
    int secNum = scanner.nextInt();
    int thirdNum = scanner.nextInt();

    int product = firstNum * secNum * thirdNum;
    System.out.println(product);
    }
    
}
