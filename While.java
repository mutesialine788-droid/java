import java.util.Scanner;

public class While {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = 5;

        while (number <= 50) {
            System.out.println(number);
            number += 5;
        }

        input.close();
    }
}