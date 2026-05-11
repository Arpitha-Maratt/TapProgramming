import java.util.Scanner;

public class CheckTwoDigitOrNot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();

        if(num > 9 && num <100){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
