package people;

public abstract class Person implements Payable, Comparable<Person> {
    private static int id_gen = 1;
    private final int id;
    private String name;
    private String surname;
    private int age;
    public Person(){ id = id_gen++; }

    public Person(String name, String surname, int age){
        this();
        setName(name);
        setSurname(surname);
        setAge(age);
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getSurname(){
        return surname;
    }

    public void setSurname(String surname){
        this.surname = surname;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age=age;
    }
    public abstract String getPosition();

    @Override
    public double getPayment(){ return 0; }

    @Override
    public String toString(){
        return getPosition() + id + ". " + name + " " + surname + age + " earns " + getPayment() + " tenge.";
    }

    @Override
    public int compareTo(Person anotherPerson){
        if(getPayment() > anotherPerson.getPayment())
            return 1;
        if(getPayment() < anotherPerson.getPayment())
            return -1;

        return 0;
    }
}
