public abstract class Person implements Payable, Comparable<Person> {
    private int id;
    private String name;
    private String surname;
    private static int counter = 0;

    public Person() {
        counter++;
        id = counter;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }

    public abstract String getPosition();
}

