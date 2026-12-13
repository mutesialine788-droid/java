
class Rectangle {

    double length;
    double width;

    double calculateArea() {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle();

        rectangle.length = 10;
        rectangle.width = 5;

        System.out.println("Area: " + rectangle.calculateArea());
    }
}
