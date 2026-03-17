package Theory;

public class Singleton {
    public static void main(String[] args) {
        StudentMenu menu1 = StudentMenu.getInstance();
        menu1.printMenu();
    }
}
class StudentMenu{
    private static StudentMenu instance = new StudentMenu();
    private StudentMenu(){

    }
    public static StudentMenu getInstance(){
        if (instance == null){
            instance = new StudentMenu();
        }
        return instance;
    }
    public void printMenu(){
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. View Students");
    }
}