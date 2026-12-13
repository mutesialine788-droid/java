
class Book {
    String title;
    String author;
    int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Java Basics", "John", 150);
        Book book2 = new Book("Python", "Mary", 200);

        book1.display();
        book2.display();
    }
}
