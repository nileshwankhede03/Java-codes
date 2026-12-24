/*
    1. Local Scope
    Jo variable method ke andar or if/for/while block ke andar banta hai.

    class Demo 
    {
        void show() {
            int age = 22;
        }
    }

    here, int age = 22;

    2. Instance Scope
    Jo variable Method ke bahar, Class ke andar,Aur static nahi hai

    class Student {
        String name;
        int age;
    }
    Here below variables are instance variable : 
    String name;
    int age;

    Qn : Ye kab bante hain?
    ans :  Jab object banta hai.

    Instance Scope (Instance Fields)
    A variable declared directly inside a class, but outside any method, and without the static keyword, is an instance field. Its scope is the entire class, every method in the class can read and modify it, but critically, every object (instance) of that class gets its own independent copy.

    3. Static Scope
    Fields marked static

    class Student {
        static String college = "MIT";
    }

    yaha : static String college; static variable hai
    Memory in : Class Area / Program Area.
    Memory

        Class Area (Method Area)

        Student.class

        college = "MIT"
*/

class Student {
    String name; // Instance scope
    int age; // Instance scope
    static String college = "MIT-WPU"; // static scope

    Student(String name, int age) { // local scope
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name is : " + name);
        System.out.println("Age is : " + age);
        System.out.println("College name is : " + college);

    }
}

public class Program1 {
    public static void main(String[] args) {
        Student s = new Student("Nilesh", 23);

        s.display();
    }
}