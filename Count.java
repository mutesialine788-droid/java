import java.util.Scanner;

public class Count{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        while (number >= 0) {
            System.out.println(number);
            number--;
        }

        input.close();
    }
}