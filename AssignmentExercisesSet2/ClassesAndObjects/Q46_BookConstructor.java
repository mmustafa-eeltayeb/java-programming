class BookQ46 {
    public String title;
    public String author;
    public int pages;

    public BookQ46(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println();
    }
}

public class Q46_BookConstructor {
    public static void main(String[] args) {
        BookQ46 firstBook = new BookQ46("Java Basics", "A. Teacher", 250);
        BookQ46 secondBook = new BookQ46("Learning OOP", "B. Writer", 180);

        firstBook.displayDetails();
        secondBook.displayDetails();
    }
}
