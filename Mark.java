import java.util.Scanner;

public class Mark{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int mark;

        do {
            System.out.print("Enter mark (0-100): ");
            mark = input.nextInt();

        } while (mark < 0 || mark > 100);

        System.out.println("Valid mark: " + mark);

        input.close();
    }
}
