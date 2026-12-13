
class Ma {

    String brand;
    String model;
    int year;

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

public class Car{
    public static void main(String[] args) {

        Ma car1 = new Ma();

        car1.brand = "Toyota";
        car1.model = "RAV4";
        car1.year = 2022;

        Ma car2 = new Ma();

        car2.brand = "BMW";
        car2.model = "X5";
        car2.year = 2024;

        car1.displayDetails();

        System.out.println();

        car2.displayDetails();
    }
}
