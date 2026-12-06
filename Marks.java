import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 0;

        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count: " + count);

        input.close();
    }
}