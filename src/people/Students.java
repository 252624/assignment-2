package people;

public class Students extends Person {
    private double gpa;

    public Students() {
        super();
    }

    public Students(String name, String surname, double gpa, int age) {
        super(name, surname, age);
        setGpa(gpa);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String getPosition() {
        return "Students";
    }

    @Override
    public double getPayment() {
        if (gpa < 2.67) return 0;

        return 36660.00;
    }

    @Override
    public String toString() {
        return getPosition() + ": " + getId() + "." + getName() + " " + getSurname() + " " + getAge() + "earns " + getPayment() + " tenge.";
    }
}
