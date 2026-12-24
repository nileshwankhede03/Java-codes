
class Person {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0 and 150");
        }

        this.age = age;
    }
}

public class ValidationDemo {
    public static void main(String[] args) {
        Person person = new Person();
        person.setAge(30);
        System.out.println(person.getAge()); // 30

        person.setAge(-5); // throws IllegalArgumentException, rejected before assignment
    }
}
