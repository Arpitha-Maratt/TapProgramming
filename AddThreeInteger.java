import java.util.Scanner;

public class AddThreeInteger {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);
    int firstNum = scanner.nextInt();
    int secNum = scanner.nextInt();
    int thirdNum = scanner.nextInt();

    int sum = firstNum + secNum+thirdNum;
    System.out.println(sum);
    }
    
}
