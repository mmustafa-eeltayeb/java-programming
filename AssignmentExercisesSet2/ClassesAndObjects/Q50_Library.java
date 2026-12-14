class LibraryBook {
    private String title;
    private boolean available;

    public LibraryBook(String title) {
        this.title = title;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not borrowed.");
        }
    }
}

public class Q50_Library {
    public static void main(String[] args) {
        LibraryBook[] books = {
            new LibraryBook("Java Basics"),
            new LibraryBook("Data Structures"),
            new LibraryBook("Object-Oriented Programming")
        };

        System.out.println("Availability before borrowing:");
        for (LibraryBook book : books) {
            System.out.println(book.getTitle() + ": " + book.isAvailable());
        }

        books[1].borrowBook();

        System.out.println("Availability after borrowing:");
        for (LibraryBook book : books) {
            System.out.println(book.getTitle() + ": " + book.isAvailable());
        }
    }
}
