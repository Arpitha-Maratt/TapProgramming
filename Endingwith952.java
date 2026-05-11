import java.util.Scanner;

public class Endingwith952 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(num % 1000 ==952){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
