package esercizio1;
public class Teacher extends Person {
    private String subject;

    public Teacher(String name, String surname, int age, String subject) {
        super(name, surname, age);
        this.subject = subject; 
    }

    @Override
    public void speak() {
        System.out.println("Ciao, mi chiamo, " + getName()+ " " + getSurname() + " e ho " + getAge() + " anni ed insegno " + subject + " .");
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

}
