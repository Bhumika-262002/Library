import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void displayBooks() {
        System.out.println("\nBooks in Library:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayUsers() {
        System.out.println("\nRegistered Users:");
        for (User user : users) {
            System.out.println(user);
        }
    }

    public void borrowBook(int userId, String isbn) {
        Book bookToBorrow = findBookByIsbn(isbn);
        if (bookToBorrow == null) {
            System.out.println("Book not found.");
            return;
        }
        if (bookToBorrow.isBorrowed) {
            System.out.println("Book is already borrowed.");
            return;
        }

        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        bookToBorrow.isBorrowed = true;
        System.out.println(user.name + " borrowed the book: " + bookToBorrow.title);
    }

    public void returnBook(String isbn) {
        Book bookToReturn = findBookByIsbn(isbn);
        if (bookToReturn == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!bookToReturn.isBorrowed) {
            System.out.println("This book was not borrowed.");
            return;
        }

        bookToReturn.isBorrowed = false;
        System.out.println("Book returned: " + bookToReturn.title);
    }

    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.isbn.equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private User findUserById(int userId) {
        for (User user : users) {
            if (user.userId == userId) {
                return user;
            }
        }
        return null;
    }
}