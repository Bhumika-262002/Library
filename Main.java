import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Sample books and users
        library.addBook(new Book("The Alchemist", "Paulo Coelho", "111"));
        library.addBook(new Book("1984", "George Orwell", "222"));

        library.addUser(new User("Alice", 1));
        library.addUser(new User("Bob", 2));

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Display Books");
            System.out.println("2. Display Users");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    library.displayUsers();
                    break;
                case 3:
                    System.out.print("Enter user ID: ");
                    int userId = scanner.nextInt();
                    System.out.print("Enter book ISBN: ");
                    String isbn = scanner.next();
                    library.borrowBook(userId, isbn);
                    break;
                case 4:
                    System.out.print("Enter book ISBN to return: ");
                    String returnIsbn = scanner.next();
                    library.returnBook(returnIsbn);
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }
}