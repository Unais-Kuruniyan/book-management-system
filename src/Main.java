import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookService manager = new BookService();
        int choice;

        do {
            System.out.println("\n----- BOOK MANAGEMENT SYSTEM -----");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book by ISBN");
            System.out.println("3. Find Books by Author");
            System.out.println("4. List Books Sorted by Publication Year");
            System.out.println("5. List All Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Enter Publication Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Genre (FICTION/SCIENCE/HISTORY/...): ");
                    Genre genre = Genre.valueOf(sc.nextLine().toUpperCase());

                    manager.addBook(new Book(title, author, isbn, year, genre));
                    break;

                case 2:
                    System.out.print("Enter ISBN to remove: ");
                    String removeIsbn = sc.nextLine();
                    try {
                        manager.removeBookByIsbn(removeIsbn);
                    } catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter Author Name: ");
                    String searchAuthor = sc.nextLine();
                    var books = manager.findBooksByAuthor(searchAuthor);
                    if (books.isEmpty()) System.out.println("No books found.");
                    else books.forEach(System.out::println);
                    break;

                case 4:
                    manager.listBooksSortedByYear();
                    break;

                case 5:
                    manager.listAll();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
