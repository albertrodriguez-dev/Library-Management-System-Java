public class Docente extends User{
    public Docente(String name, String id) {
        super(name, id);
    }

    @Override
    public int getLoanLimit(){
        return 5;

    }

    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("type: Teacher: ");
        System.out.println("Book LImit: " + getLoanLimit());
    }

}
