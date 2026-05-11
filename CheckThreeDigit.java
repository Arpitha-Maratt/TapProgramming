import java.util.Scanner;

public class CheckThreeDigit {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();

        if(num >= 100 && num <1000){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
