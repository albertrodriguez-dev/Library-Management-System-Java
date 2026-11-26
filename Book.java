public class Book {

    // Private para proteger los datos del libro
    private String title;
    private String author;
    private String publisher;
    private int anio;
    private boolean available;
    private String ordernumber;

    // Constructor
    public Book(String title, String author, String publisher,
                int anio, String ordernumber) {
        // Usamos setters para validar los datos
        setTitle(title);
        setAuthor(author);
        setAnio(anio);
        this.publisher = publisher;
        this.ordernumber = ordernumber;
        // Un libro nuevo siempre comienza disponible
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "The title cannot be empty"
            );
        }
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException(
                    "The author cannot be empty"
            );
        }
        this.author = author;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio < 1450) {
            throw new IllegalArgumentException(
                    "The year must be 1450 or later"
            );
        }
        this.anio = anio;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getOrdernumber() {
        return ordernumber;
    }

    // Getter booleano: no usamos setAvailable
    // porque el estado solo cambia al prestar o devolver
    public boolean isDisponible() {
        return available;
    }

    // Prestamos solo si el libro está disponible
    public void borrow() {
        if (!available) {
            throw new IllegalStateException(
                    "The book is already borrowed"
            );
        }
        available = false;
    }

    // Devolvemos solo si el libro está prestado
    public void returnBook() {
        if (available) {
            throw new IllegalStateException(
                    "The book is already available"
            );
        }
        available = true;
    }

    // Mostramos los datos para consultar el catálogo
    public void ShowSummary() {
        System.out.println("Name: " + title + "\nAuthor: " + author + "\nPublisher: " + publisher +
                "\nYear: " + anio + "\nOrder number: " + ordernumber + "\nIs available: " + available);
    }
}