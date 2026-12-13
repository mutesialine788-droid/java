
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secretNumber = 7;
        int guess;

        do {
            System.out.print("Guess the number: ");
            guess = input.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high!");
            } 
            else if (guess < secretNumber) {
                System.out.println("Too low!");
            } 
            else {
                System.out.println("Correct! You won.");
            }

        } while (guess != secretNumber);

        input.close();
    }
}
