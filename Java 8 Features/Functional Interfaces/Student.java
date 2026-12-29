
public class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public static void main(String[] args) {
        StudentCheck passed = s -> s.marks >= 35;
        StudentCheck distinction = s -> s.marks >= 75;

        StudentCheck finalCheck = passed.and(distinction);

        Student rahul = new Student("Rahul", 80);
        Student amit = new Student("Amit", 50);

        System.out.println(finalCheck.test(rahul));
        System.out.println(finalCheck.test(amit));
    }
}

@FunctionalInterface
interface StudentCheck {
    // Abstract Method
    boolean test(Student s);

    // Default Method
    default StudentCheck and(StudentCheck other) {
        return t -> this.test(t) && other.test(t);
    }
}

/*
Return Type – Machine Example
Return Type म्हणजे method मधून आपल्याला काय परत मिळणार आहे.

समजा, आपल्याकडे Student चं एक मशीन आहे.
1. boolean Return Type
static boolean isPassed(Student s) {
    return s.marks >= 35;
}


- Student दिला की लगेच उत्तर मिळतं.
- true किंवा false मिळतं.
म्हणजे: Student दे आणि लगेच उत्तर घे.
2. Functional Interface Return Type
static StudentCheck getPassCheck() {
    return s -> s.marks >= 35;
}


- ही method आपल्याला एक मशीन तयार करून देते.
- त्या मशीनमध्ये कोणत्याही Student ची माहिती टाकू शकतो.
- ते मशीन true किंवा false उत्तर देईल.
StudentCheck check = getPassCheck();

check.test(rahul);  // true
check.test(amit);   // false


म्हणजे: उत्तर देणारं मशीन तयार करून दे, जे आपण पुन्हा पुन्हा वापरू शकतो.
लक्षात ठेवण्याची Trick
Return Type	सोपा अर्थ
boolean	लगेच उत्तर दे
StudentCheck	उत्तर देणारं मशीन दे
महत्त्वाचं: Functional Interface चा return type वापरतो, जेव्हा आपल्याला लगेच उत्तर नको असतं, तर नंतर वापरता येईल असं काम (Lambda) परत द्यायचं असतं.
*/