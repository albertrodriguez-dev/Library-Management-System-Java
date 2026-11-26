
import java.util.ArrayList;

public abstract class User {

    private String name;
    private String id;
    private ArrayList<Book> borrowedBooks;

    public User(String name, String id) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id cannot be empty");
        }

        this.name = name;
        this.id = id;
        borrowedBooks = new ArrayList<Book>();
    }

    public String getname () {
        return name;
    }

    public String getid () {
        return id;
    }

    public int getBorrowedCount() {
        return borrowedBooks.size();
    }

    public abstract int getLoanLimit();

    // Consultamos el límite de cada usuario mediante polimorfismo.
    public void validateCanBorrow() {
        if(getBorrowedCount() >= getLoanLimit()) {
            throw new IllegalStateException(
                    "you have reached your loan limit");
        }
    }
    // Guardamos el libro para llevar la cuenta de sus préstamos.
    public void registerLoan(Book book) {
        borrowedBooks.add(book);
    }

    // Check that the user borrowed this book before allowing its return.
    public boolean hasBorrowed(Book book) {
        for (Book borrowedBook : borrowedBooks) {
            if (borrowedBook == book) {
                return true;
            }
        }

        return false;
    }


    // Quitamos el libro para liberar un espacio de préstamo.
    public void registerReturn(Book book) {
        borrowedBooks.remove(book);
    }


    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Books borrowed: " + borrowedBooks.size());
    }



}



