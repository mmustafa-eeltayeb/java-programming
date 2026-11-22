package com.student;

import java.util.Scanner;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class App {

    private static final int MAX_BOOKS = 20;
    private static final int MAX_READING_LIST = 20;

    private static final String WEBSITE_URL = "https://books.toscrape.com/";

    private static final String AUTHOR_UNAVAILABLE =
            "Not available in the provided source";

    private static final Scanner input = new Scanner(System.in);

    private static final String[][] books = new String[MAX_BOOKS][3];
    private static int bookCount = 0;

    private static final String[][] readingList =
            new String[MAX_READING_LIST][3];

    private static int readingCount = 0;

    public static void main(String[] args) {

        System.out.println("===== GUTENBERG BOOK EXPLORER =====");
        System.out.println("Loading books from Books to Scrape...\n");

        loadBooks();

        int choice;

        do {
            showMenu();

            choice = readInteger("Enter your choice: ");

            if (choice == 1) {

                exploreBooks();

            } else if (choice == 2) {

                System.out.print("Enter book title to search: ");
                String title = input.nextLine().trim();

                searchBook(title);

            } else if (choice == 3) {

                System.out.print("Enter author name to search: ");
                String author = input.nextLine().trim();

                searchBook(author, true);

            } else if (choice == 4) {

                addBook();

            } else if (choice == 5) {

                viewReadingList();

            } else if (choice == 6) {

                removeBook();

            } else if (choice == 7) {

                displayBookDetails();

            } else if (choice == 0) {

                System.out.println("Thank you for using Gutenberg Book Explorer!");

            } else {

                System.out.println("Invalid choice. Please select a valid option.");
            }

        } while (choice != 0);

        input.close();
    }

    // Load books from the website using JSoup

    private static void loadBooks() {

        try {
            Document doc = Jsoup.connect(WEBSITE_URL)
                    .userAgent("Mozilla/5.0")
                    .timeout(15000)
                    .get();

            Elements bookElements = doc.select("article.product_pod");

            for (Element bookElement : bookElements) {

                if (bookCount >= MAX_BOOKS) {
                    break;
                }

                Element bookLink = bookElement.selectFirst("h3 a");

                if (bookLink != null) {

                    String title = bookLink.attr("title").trim();

                    if (title.isEmpty()) {
                        title = bookLink.text().trim();
                    }

                    String url = bookLink.absUrl("href");

                    if (!url.isEmpty()) {

                        books[bookCount][0] = title;
                        books[bookCount][1] = AUTHOR_UNAVAILABLE;
                        books[bookCount][2] = url;

                        bookCount++;
                    }
                }
            }

            System.out.println("Successfully loaded " + bookCount + " books.");
            System.out.println();

        } catch (Exception e) {

            System.out.println("Connection error: " + e.getMessage());
            System.out.println("Books could not be loaded.\n");
        }
    }

    // Display the main menu

    private static void showMenu() {

        System.out.println("\n===== GUTENBERG BOOK EXPLORER =====");
        System.out.println("1. Explore Books");
        System.out.println("2. Search by Title");
        System.out.println("3. Search by Author");
        System.out.println("4. Add Book to Reading List");
        System.out.println("5. View Reading List");
        System.out.println("6. Remove Book");
        System.out.println("7. Display Book Details");
        System.out.println("0. Exit");
        System.out.println("----------------------------------");
    }

    // Read and validate integer input

    private static int readInteger(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            try {

                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Explore and display all available books

    private static void exploreBooks() {

        if (bookCount == 0) {

            System.out.println("No books are available.");
            return;
        }

        System.out.println("\n===== AVAILABLE BOOKS =====");

        for (int i = 0; i < bookCount; i++) {

            System.out.println("\nBook " + (i + 1));
            printBook(i);
        }
    }

    // Search books by title

    static void searchBook(String title) {

        if (title.isEmpty()) {

            System.out.println("Please enter a book title.");
            return;
        }

        boolean found = false;

        System.out.println("\n===== SEARCH RESULTS =====");

        for (int i = 0; i < bookCount; i++) {

            if (books[i][0].toLowerCase().contains(title.toLowerCase())) {

                System.out.println("\nBook " + (i + 1));
                printBook(i);

                found = true;
            }
        }

        if (!found) {

            System.out.println("No books found matching your search.");
        }
    }

    // Overloaded method for searching by author or title

    static void searchBook(String keyword, boolean searchByAuthor) {

        if (keyword.isEmpty()) {

            System.out.println("Please enter a search keyword.");
            return;
        }

        if (searchByAuthor) {

            System.out.println("\nAuthor search is currently unavailable.");
            System.out.println(
                    "The selected website does not provide consistent structured author information."
            );

        } else {

            searchBook(keyword);
        }
    }

    // Add a selected book to the reading list

    private static void addBook() {

        if (bookCount == 0) {

            System.out.println("No books are available to add.");
            return;
        }

        if (readingCount >= MAX_READING_LIST) {

            System.out.println("Reading list is full.");
            return;
        }

        System.out.println("\n===== SELECT A BOOK TO ADD =====");

        for (int i = 0; i < bookCount; i++) {

            System.out.println((i + 1) + ". " + books[i][0]);
        }

        int selectedBook = readInteger("Enter book number: ");

        if (selectedBook < 1 || selectedBook > bookCount) {

            System.out.println("Invalid book number.");
            return;
        }

        int selectedIndex = selectedBook - 1;

        for (int i = 0; i < readingCount; i++) {

            if (readingList[i][2].equals(books[selectedIndex][2])) {

                System.out.println("This book is already in your reading list.");
                return;
            }
        }

        readingList[readingCount][0] = books[selectedIndex][0];
        readingList[readingCount][1] = books[selectedIndex][1];
        readingList[readingCount][2] = books[selectedIndex][2];

        readingCount++;

        System.out.println("Book added successfully to your reading list.");
    }

    // Display all books saved in the reading list

    private static void viewReadingList() {

        System.out.println("\n===== MY READING LIST =====");

        if (readingCount == 0) {

            System.out.println("Your reading list is empty.");
            return;
        }

        for (int i = 0; i < readingCount; i++) {

            System.out.println("\nBook " + (i + 1));
            System.out.println("Title: " + readingList[i][0]);
            System.out.println("Author: " + readingList[i][1]);
            System.out.println("URL: " + readingList[i][2]);
        }
    }

    // Remove a book from the reading list

    private static void removeBook() {

        if (readingCount == 0) {

            System.out.println("Your reading list is empty.");
            return;
        }

        viewReadingList();

        int selectedBook = readInteger("\nEnter book number to remove: ");

        if (selectedBook < 1 || selectedBook > readingCount) {

            System.out.println("Invalid book number.");
            return;
        }

        int selectedIndex = selectedBook - 1;

        for (int i = selectedIndex; i < readingCount - 1; i++) {

            for (int j = 0; j < 3; j++) {

                readingList[i][j] = readingList[i + 1][j];
            }
        }

        readingCount--;

        for (int j = 0; j < 3; j++) {

            readingList[readingCount][j] = null;
        }

        System.out.println("Book removed successfully.");
    }

    // Display complete details of a selected book

    private static void displayBookDetails() {

        if (bookCount == 0) {

            System.out.println("No books are available.");
            return;
        }

        System.out.println("\n===== SELECT A BOOK =====");

        for (int i = 0; i < bookCount; i++) {

            System.out.println((i + 1) + ". " + books[i][0]);
        }

        int selectedBook = readInteger("Enter book number: ");

        if (selectedBook < 1 || selectedBook > bookCount) {

            System.out.println("Invalid book number.");
            return;
        }

        int selectedIndex = selectedBook - 1;

        System.out.println("\n===== BOOK DETAILS =====");
        System.out.println("Title: " + books[selectedIndex][0]);
        System.out.println("Author: " + books[selectedIndex][1]);
        System.out.println("Gutenberg URL: " + books[selectedIndex][2]);
    }

    // Print one book from the catalog

    private static void printBook(int index) {

        System.out.println("Title: " + books[index][0]);
        System.out.println("Author: " + books[index][1]);
        System.out.println("URL: " + books[index][2]);
    }
}