import java.util.Scanner;

public class EndingWithSeven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();
        if(num % 10 ==7){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
