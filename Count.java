
public class Count {
    public static void main(String[] args) {

        int[] numbers = {20, 60, 75, 30, 90, 45};

        int count = 0;

        for (int number : numbers) {

            if (number > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50: " + count);
    }
}