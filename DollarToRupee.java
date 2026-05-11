import java.util.Scanner;

public class DollarToRupee {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float dollar = 82.73f;
        
        int num = scanner.nextInt();
        float rupee = num * dollar;
        System.out.printf("%.4f",rupee);



    }
}
