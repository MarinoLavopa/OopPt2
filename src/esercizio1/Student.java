package esercizio1;
public class Student extends Person {
    private int average;

    public Student(String name, String surname, int age, int average) {
        super(name, surname, age);
        this.average = average;
        
    }

    @Override
    public void speak() {
        System.out.println("Ciao, mi chiamo, " + getName()+ " " + getSurname() + " e ho " + getAge() + " anni e la mia media è " + average  + " .");
    }

    public int getAverage() {
        return average;
    }

    public void setAverage(int average) {
        this.average = average;
    }

}
