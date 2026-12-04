class Book {
    private String title;
    private String author;

    Book(String title) {
        this.title = title;
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println("Title : " + title);
        System.out.println("Author: " + (author == null ? "(not set)" : author));
    }
}

public class libraryProb {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics");

        Book b2 = new Book("Clean Code", "Robert");

        b1.display();
        System.out.println();
        b2.display();
    }
}