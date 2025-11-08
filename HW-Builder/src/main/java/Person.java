
import java.util.OptionalInt;

public class Person {
    protected final String name;
    protected final String surname;
    protected int age = -1;
    private String city;


    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public Person(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public Person(String name, String surname, int age, String city) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.city = city;
    }


    public boolean hasAge() {
        return age >= 0;
    }

    public boolean hasCity() {
        return city != null;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public OptionalInt getAge() {
        return OptionalInt.of(age);
    }

    public String getCity() {
        return city;
    }


    public void setCity(String city) {
        this.city = city;
    }

    public void happyBirthday() {
        age++;
    }


    @Override
    public String toString() {
        if (hasAge() && hasCity()) {
            return name + " " + surname + " " + age + " " + city;
        } else if (hasAge()) {
            return name + " " + surname + " " + age;
        } else if (hasCity()) {
            return name + " " + surname + " " + city;
        }
        return "";
    }

    @Override
    public int hashCode() {
        if (hasAge() && hasCity()) {
            return name.hashCode() + surname.hashCode() + age + city.hashCode();
        } else if (hasAge()) {
            return name.hashCode() + surname.hashCode() + age;
        } else if (hasCity()) {
            return name.hashCode() + surname.hashCode() + city.hashCode();
        }
        return 0;
    }


    public PersonBuilder newChildBuilder() {
        return new PersonBuilder()
                .setSurname(this.surname)
                .setCity(this.city)
                .setAge(0);
    }
}
