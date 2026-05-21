import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
    }

    // View all books
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("\n--- All Books ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    // Search book by title
    public void searchBook(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook Found: " + book);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found: " + title);
        }
    }

    // Issue a book
    public void issueBook(String title, String borrower) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isIssued()) {
                    System.out.println("Sorry, this book is already issued to: " + book.getIssuedTo());
                } else {
                    book.setIssued(true);
                    book.setIssuedTo(borrower);
                    System.out.println("Book issued successfully to " + borrower);
                }
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }

    // Return a book
    public void returnBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isIssued()) {
                    System.out.println("This book was not issued.");
                } else {
                    System.out.println("Book returned successfully by: " + book.getIssuedTo());
                    book.setIssued(false);
                    book.setIssuedTo(null);
                }
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }

    // View all issued books
    public void viewIssuedBooks() {
        boolean found = false;
        System.out.println("\n--- Issued Books ---");
        for (Book book : books) {
            if (book.isIssued()) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books are currently issued.");
        }
    }
}
