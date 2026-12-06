import java.util.Scanner;

public class Pass {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String password;

        do {
            System.out.print("Enter password: ");
            password = input.next();

        } while (!password.equals("Java123"));

        System.out.println("Correct password!");

        input.close();
    }
}
