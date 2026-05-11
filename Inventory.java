import java.util.ArrayList;

public class Inventory {
    private ArrayList<Book> mainInventory;
    private ArrayList<Book> lendingInventory;

    public Inventory() {
        mainInventory = new ArrayList<>();
        lendingInventory = new ArrayList<>();
    }

    public void addBook(Book book) {
        mainInventory.add(book);
    }

    public boolean borrowBook(int id) {
        for (Book book : mainInventory) {
            if (book.getId() == id) {
                mainInventory.remove(book);
                lendingInventory.add(book);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(int id) {
        for (Book book : lendingInventory) {
            if (book.getId() == id) {
                lendingInventory.remove(book);
                mainInventory.add(book);
                return true;
            }
        }
        return false;
    }

    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for (Book book : mainInventory) {
            book.printBookInfo();
        }
    }

    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> results = new ArrayList<>();

        for (Book book : mainInventory) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }

        return results;
    }

    public int getMainInventoryCount() {
        return mainInventory.size();
    }

    public boolean isIdAvailable(int id) {
        for (Book book : mainInventory) {
            if (book.getId() == id) {
                return false;
            }
        }

        for (Book book : lendingInventory) {
            if (book.getId() == id) {
                return false;
            }
        }

        return true;
    }
}