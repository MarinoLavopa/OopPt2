package esercizio1;
public class App {
  
    public static void main(String[] args) {
        Student student = new Student("Petro", "Rossi", 20, 8);
        
        Teacher teacher = new Teacher("Giovanni", "Verdi", 40, "Matematica");

        student.speak();
        teacher.speak();
    }
}
