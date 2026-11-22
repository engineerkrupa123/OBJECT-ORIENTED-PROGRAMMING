class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;

        totalBooks++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    // Search by Book ID
    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found:");
            display();
        }
    }

    // Search by Book Name
    void search(String t) {
        if (title.compareTo(t) == 0) {
            System.out.println("Book found:");
            display();
        }
    }

    // Find costlier book without using this
   
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming",
                          "James Gosling", 500);

        Book b2 = new Book(102, "Python Programming",
                          "Guido Rossum", 600);

        Book b3 = new Book(103, "Data Structures",
                          "Mark Allen", 450);

        System.out.println("Book 1 Details:");
        b1.display();

        System.out.println("\nBook 2 Details:");
        b2.display();

        System.out.println("\nBook 3 Details:");
        b3.display();

        // Search by ID
        System.out.println("\nSearching by Book ID:");
        b1.search(101);

        // Search by Book Name
        System.out.println("\nSearching by Book Name:");
        b2.search("Python Programming");

        // Find costlier book
        System.out.println("\nCostlier Book between Book 1 and Book 2:");

        Book costly;

        if (b1.price > b2.price) {
            costly = b1;
        } else {
            costly = b2;
        }

        costly.display();

        System.out.println("\nTotal Number of Books: " + Book.totalBooks);
        System.out.println("Krupa H Reddy,USN-1WN25CS114");
    }
}
