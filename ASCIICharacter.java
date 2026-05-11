import java.util.Scanner;

public class ASCIICharacter {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     char ascii = scanner.nextLine().charAt(0);
     System.out.println((int)ascii);
    }
}


