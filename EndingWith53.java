import java.util.Scanner;

public class EndingWith53 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(num % 100 ==53){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
