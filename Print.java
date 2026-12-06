import java.util.Scanner;

public class Print {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = 1;

        while (number <= 15) {
            System.out.println(number);
            number++;
        }

        input.close();
    }
}