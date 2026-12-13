
public class Main {
    public static void main(String[] args) {

        int[] numbers = {15, 40, 10, 80, 25};

        int largest = numbers[0];

        for (int number : numbers) {

            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("Largest value = " + largest);
    }
}