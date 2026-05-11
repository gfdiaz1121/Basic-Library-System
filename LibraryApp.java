import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("Basic Library System");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            try {
                int option = Integer.parseInt(scanner.nextLine());

                switch (option) {
                    case 1:
                        System.out.print("Enter book ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        if (!inventory.isIdAvailable(id)) {
                            System.out.println("A book with this ID already exists.");
                            break;
                        }

                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter author: ");
                        String author = scanner.nextLine();

                        System.out.print("Enter ISBN number: ");
                        String isbnNumber = scanner.nextLine();

                        System.out.print("Enter number of pages: ");
                        int pages = Integer.parseInt(scanner.nextLine());

                        Book book = new Book(id, title, author, isbnNumber, pages);
                        inventory.addBook(book);

                        System.out.println("Book added to the library.");
                        break;

                    case 2:
                        System.out.print("Enter the ID of the book to borrow: ");
                        int borrowId = Integer.parseInt(scanner.nextLine());

                        if (inventory.borrowBook(borrowId)) {
                            System.out.println("Book successfully borrowed.");
                        } else {
                            System.out.println("Book not found or already borrowed.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter the ID of the book to return: ");
                        int returnId = Integer.parseInt(scanner.nextLine());

                        if (inventory.returnBook(returnId)) {
                            System.out.println("Book successfully returned.");
                        } else {
                            System.out.println("Book is not in the lending list.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter full or partial title: ");
                        String searchTitle = scanner.nextLine();

                        ArrayList<Book> results = inventory.searchByTitle(searchTitle);

                        if (results.isEmpty()) {
                            System.out.println("No matching book found.");
                        } else {
                            for (Book result : results) {
                                result.printBookInfo();
                            }
                        }
                        break;

                    case 5:
                        inventory.printAll();
                        break;

                    case 6:
                        running = false;
                        System.out.println("Exiting the program. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose between 1 and 6.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred.");
            }
        }

        scanner.close();
    }
}