import java.util.ArrayList;

public class Biblioteca {

    private String title;
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>(); // Guardamos los usuarios para poder asociarlos con sus préstamos.


    public Biblioteca(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("The library name cannot be empty"
            );
        }
        this.title = title;
    }


    public User findUser(String id) {
        for (User user : users) {
            if(user.getid().equals(id)) {  //Obtiene su ID y lo compara con el ID buscado. equals() compara el contenido de los textos.
                return user;
            }
        }
        return null;
    }

    public void registerUser(User user) {
        // Evitamos IDs repetidos porque identifican a cada usuario.
        if (findUser(user.getid()) != null) {
            throw new IllegalArgumentException("A user with this ID already exists");
        }
        users.add(user);
    }

    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found or registered");
            return;
        }
        for (User user : users) {
            user.showInfo();
            System.out.println();
        }
    }


    // Evitamos agregar libros null al catálogo
    public void toAddBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("The book cannot be null"
            );
        }

        books.add(book);
    }

    // Usamos for-each para mostrar todos los libros
    public void toMakeList() {
        System.out.println(
                "Books of " + title + " (" + books.size() + ")"
        );

        if (books.isEmpty()) {
            System.out.println("No books");
            return;
        }

        for (Book book : books) {
            System.out.println();
            book.ShowSummary();
        }
    }

    // Buscamos sin distinguir mayúsculas de minúsculas
    public Book ToSearchBook(String title) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("The title cannot be empty"
            );
        }

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {   //lo compara con el título buscado, sin distinguir mayúsculas y minúsculas. Por ejemplo, "Animal Farm" coincide con "animal farm".
                return book;
            }
        }

        // null indica que no encontramos el libro
        return null;
    }

    // Buscamos primero para evitar prestar un libro inexistente
    public void borrowBook(String id, String title) {
        User user = findUser(id);


        if (user == null) {
            throw new IllegalArgumentException("User not found: " + id);
        }

        Book book = ToSearchBook(title);
        if (book == null) {
            throw new IllegalArgumentException("Book not found: " + title);
        };
        // Book controla si el préstamo está permitido

        // Check the loan limit before changing any state.
        user.validateCanBorrow();
        book.borrow();
        user.registerLoan(book);


    }


    public void returnBook(String id, String title) {
        User user = findUser(id);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + id);

        }
        Book book = ToSearchBook(title);
        if (book == null) {
            throw new  IllegalArgumentException("Book not Enconter: " + title);
        }


        // check owenership before changing the book avalabilty
        if(!user.hasBorrowed(book)){
            throw new IllegalArgumentException("This user did not borrow this book");
        }
         book.returnBook();
        user.registerReturn(book);


    }

    // Contamos solo los libros que están disponibles
    public int countAvailableBooks() {
        int count = 0;

        for (Book book : books) {
            if (book.isDisponible()) {
                count++;
            }
        }

        return count;
    }
}