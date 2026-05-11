import java.util.Scanner;

public class EndingWithZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();

        if(num % 10==0){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
