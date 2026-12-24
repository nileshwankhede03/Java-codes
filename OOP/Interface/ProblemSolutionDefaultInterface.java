
public interface ProblemSolutionDefaultInterface {
    public void display1();

    default public void display2() {
        System.out.println("second one");
    }
}

class Car1 implements ProblemSolutionDefaultInterface {
    public void display1() {
        System.out.println("first one");
    }
}

class Car2 implements ProblemSolutionDefaultInterface {
    public void display1() {
        System.out.println("second one");
    }
}

/*
 * लक्षात ठेवा
 * - Abstract Method → Implement करणे बंधनकारक.
 * - Default Method → Implement करणे बंधनकारक नाही.
 * - Default Method → Interface मध्ये आधीच Method Body असते.
 * - गरज असल्यास Default Method Override करू शकतो.
 * 
 * लक्षात ठेवा: दोन Interfaces मध्ये Same Default Method असल्यास Implementing Class ने ती Method स्वतः Override करणे आवश्यक आहे.
 */