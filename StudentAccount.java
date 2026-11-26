
public class StudentAccount extends User {

    public StudentAccount(String name, String id) {
        super(name, id);
    }

    @Override
    public int getLoanLimit() {
        return 3;
    }

    @Override
    public void showInfo() {
        super.showInfo();

        System.out.println("Type: Student");
        System.out.println("Book Limite Prestamo: " + getLoanLimit());
    }
}