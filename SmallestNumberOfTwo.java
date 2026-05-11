import java.util.Scanner;

public class SmallestNumberOfTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        

        int smallest = (num1 < num2) ? num1 : num2;
    
        System.out.println(smallest);
}
}