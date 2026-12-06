import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        do {
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            choice = input.nextInt();

            if (choice >= 1 && choice <= 3) {

                System.out.print("Enter first number: ");
                int a = input.nextInt();

                System.out.print("Enter second number: ");
                int b = input.nextInt();

                if (choice == 1) {
                    System.out.println("Result: " + (a + b));
                } else if (choice == 2) {
                    System.out.println("Result: " + (a - b));
                } else if (choice == 3) {
                    System.out.println("Result: " + (a * b));
                }
            }

        } while (choice != 4);

        input.close();
    }
}