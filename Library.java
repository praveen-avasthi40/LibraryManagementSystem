import java.util.*;

public class Library {
    private List<Book> books;

    public Library() {
        books = FileHandler.loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        FileHandler.saveBooks(books);
        System.out.println("Book added successfully.");
    }

    public void removeBook(int id) {
        boolean removed = books.removeIf(b -> b.getId() == id);
        if (removed) {
            FileHandler.saveBooks(books);
            System.out.println("Book removed.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void searchBook(String keyword) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b.getId() + " | " + b.getTitle() + " | " + b.getAuthor());
                found = true;
            }
        }
        if (!found) System.out.println("No book found.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }
        for (Book b : books) {
            System.out.println(b.getId() + " | " + b.getTitle() + " | " + b.getAuthor());
        }
    }
}