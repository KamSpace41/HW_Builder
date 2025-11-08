public class PersonBuilder {
    private String name;
    private String surname;
    private int age = -1;
    private String city;

    public PersonBuilder setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым или null");
        }
        this.name = name.trim();
        return this;
    }

    public PersonBuilder setSurname(String surname) {
        if (surname == null || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("Фамилия не может быть пустой или null");
        }
        this.surname = surname.trim();
        return this;
    }

    public PersonBuilder setAge(int age) {
        if (age < 0 || age > 100) {
            throw new IllegalArgumentException("Возраст должен быть в диапазоне от 0 до 100 лет");
        }
        this.age = age;
        return this;
    }

    public PersonBuilder setCity(String city) {
        this.city = city;
        return this;
    }

    public Person build() {

        if (name == null) {
            throw new IllegalStateException("Имя является обязательным полем");
        }
        if (surname == null) {
            throw new IllegalStateException("Фамилия является обязательным полем");
        }


        Person person;
        if (age >= 0) {
            person = new Person(name, surname, age);
        } else {
            person = new Person(name, surname);
        }

        if (city != null) {
            person.setCity(city);
        }

        return person;
    }


    public boolean hasName() {
        return name != null;
    }

    public boolean hasSurname() {
        return surname != null;
    }

    public boolean hasAge() {
        return age >= 0;
    }

    public boolean hasCity() {
        return city != null;
    }
}