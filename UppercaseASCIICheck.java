import java.util.Scanner;

public class UppercaseASCIICheck {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     int num = scanner.nextInt();

        if(num >=65 && num <=90 ){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    
    }
}
