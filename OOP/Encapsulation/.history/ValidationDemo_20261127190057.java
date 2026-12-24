
class Person {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age){
        if(age < 0 || age > 150){
            throw new IllegalArgumentException();
        }
    }
}

public class ValidationDemo {
    public static void main(String[] args) {

    }
}
