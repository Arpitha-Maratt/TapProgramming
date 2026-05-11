import java.util.Scanner;

public class ThreeDigitNumberAndMultipleOfTwoFiveAndTen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();

        if(num >=100 && num <=999 && num % 10==0){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
