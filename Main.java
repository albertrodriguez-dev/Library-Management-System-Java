import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // create new estudent
        StudentAccount student1 = new StudentAccount("Carlos Rodriguez", "001");
        student1.showInfo();

        // Crear un nuevo docente
        Docente docente1 = new Docente("Maria", "002");
        docente1.showInfo();

        // Create the library
        Biblioteca biblioteca1 = new Biblioteca("Main Library");

        // Create 5 books
        Book book1 = new Book("Don Quijote", "Cervantes", "Editorial A", 1605, "001");
        Book boo2 = new Book("1984", "George Orwell", "Editorial B", 1949, "002");
        Book book3 = new Book("To Kill a Mockingbird", "Harper Lee", "J. B. Lippincott", 1960, "003");
        Book book4 = new Book("Python Basics", "Mary Johnson", "Editorial D", 2021, "004");
        Book book5 = new Book("Animal Farm", "George Orwell", "Secker & Warburg", 1945, "005");

        // Add books to the library
        biblioteca1.toAddBook(book1);
        biblioteca1.toAddBook(boo2);
        biblioteca1.toAddBook(book3);
        biblioteca1.toAddBook(book4);
        biblioteca1.toAddBook(book5);

        // To register new users
        biblioteca1.registerUser(student1);
        biblioteca1.registerUser(docente1);


        Scanner scanner = new Scanner(System.in);
        int alternative = -1;

        // to keep going until the user press cero

        while (alternative != 0) {
            System.out.println("\nLIBRARY MENU");
            System.out.println("1. View books");
            System.out.println("2. Add book");
            System.out.println("3. Search book");
            System.out.println("4. Register user");
            System.out.println("5. Borrow book");
            System.out.println("6. Return book");
            System.out.println("7. View users");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try {
                alternative = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a the correct option or  number.");
                continue;
            }

            try {
                switch (alternative) {
                    case 1:
                        biblioteca1.toMakeList();
                        break;

                    case 2: {
                        System.out.print("Enter the book title: ");
                        String title = scanner.nextLine().trim();
                        System.out.print("Enter the author: ");
                        String author = scanner.nextLine().trim();
                        int year;
                        System.out.print("Enter the year: ");
                        while (true) {
                            try {year = Integer.parseInt(scanner.nextLine().trim());
                                break;
                            } catch (NumberFormatException e) {System.out.print("Please enter the correct option or  number. ");
                            }
                        }
                        Book newBook = new Book(title, author, "", year, "");

                        biblioteca1.toAddBook(newBook);
                        System.out.println("Book added successfully.");
                        break;
                    }
                    case 3: {
                        System.out.print("Enter the book title: ");
                        String searchTitle = scanner.nextLine().trim();
                        Book foundBook = biblioteca1.ToSearchBook(searchTitle);
                        if (foundBook == null) {
                            System.out.println("Book not found.");
                        } else {
                            foundBook.ShowSummary();
                        }
                        break;
                    }

                    case 4: {
                        System.out.print("Enter user type (1. Student, 2. Teacher): ");
                        int userType;
                        while (true) {
                            try {userType = Integer.parseInt(scanner.nextLine().trim());
                                break;
                            } catch (NumberFormatException e) {System.out.print("Please enter the correct option or  number. ");}
                        }
                        if (userType != 1 && userType != 2) {System.out.println("Please choose 1 or 2.");
                            break;
                        }

                        System.out.print("Enter the name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter the ID: ");
                        String id = scanner.nextLine().trim();

                        if (userType == 1) {
                            StudentAccount student = new StudentAccount(name, id);
                            biblioteca1.registerUser(student);
                        } else {
                            Docente teacher = new Docente(name, id);
                            biblioteca1.registerUser(teacher);
                        }

                        System.out.println("User registered correctly.");
                        break;
                    }

                    case 5: {
                        System.out.print("Enter the user ID: ");
                        String userId = scanner.nextLine().trim();
                        System.out.print("Enter the book title: ");
                        String bookTitle = scanner.nextLine().trim();
                        //  confirmando el prestamos
                        biblioteca1.borrowBook(userId, bookTitle);
                        System.out.println("Book borrowed successfully.");

                        break;
                    }

                    case 6: {
                        System.out.print("Enter the user ID: ");
                        String userId = scanner.nextLine().trim();
                        System.out.print("Enter the book title: ");
                        String bookTitle = scanner.nextLine().trim();
                        biblioteca1.returnBook(userId, bookTitle);
                        System.out.println("Book returned successfully.");
                        break;
                    }

                    case 7:
                        biblioteca1.listUsers();
                        break;

                    case 0:
                        System.out.println("Goodbye Thank you! Enjoy the book! And Remember, it has a letter (R) Means Returning (-_-)");
                        break;

                    default:
                        System.out.println("This option is not available yet.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();







    }
}







//        // Search for a book
//        Book finding = biblioteca1.ToSearchBook("1984");
//
//        if (finding == null) {
//            System.out.println("Book not found");
//        } else {
//            finding.ShowSummary();
//        }
//
//        // Borrow one book
//        biblioteca1.borrowBook("001","1984");
//        System.out.println("\n1984 was borrowed successfully");
//
//        // Try borrowing the same book again
//        // We catch the error so the program can continue
//        try {
//            biblioteca1.borrowBook("001","1984");
//        } catch (IllegalStateException e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//
//        // Try borrowing a book that does not exist
//        try {
//            biblioteca1.borrowBook("ID del usuario", "Unknown Book");
//        } catch (IllegalArgumentException e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//
//        // Show the updated catalog
//        System.out.println("\nLIBRARY CATALOG");
//        biblioteca1.toMakeList();
//
//        // Count the books that are still available
//        System.out.println(
//                "\nAvailable books: " + biblioteca1.countAvailableBooks()
//        );
