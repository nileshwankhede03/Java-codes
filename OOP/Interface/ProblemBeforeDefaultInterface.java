// step 1 : before adding 1 new abstract method in interface

// interface ProblemBeforeDefaultInterface {
//     public void display1();
// }

// class Car1 implements ProblemBeforeDefaultInterface {
//     public void display1() {
//         System.out.println("first one");
//     }
// }

// class Car2 implements ProblemBeforeDefaultInterface {
//     public void display1() {
//         System.out.println("second one");
//     }
// }

// step 2 : after adding 1 more abstract method , all junya classes la compilation Error yenar.
// Java 8 च्या आधी ही एक मोठी अडचण होती.
// ही अडचण दूर करण्यासाठी Java 8 मध्ये Default Methods आणल्या.
// आता Interface मध्ये नवीन Default Method जोडली, तरी जुन्या Implementing Classes चा Code न बदलता काम करू शकतो.

interface ProblemBeforeDefaultInterface {
    public void display1();

    public void display2();
}

class Car1 implements ProblemBeforeDefaultInterface {
    public void display1() {
        System.out.println("first one");
    }
}

class Car2 implements ProblemBeforeDefaultInterface {
    public void display1() {
        System.out.println("second one");
    }
}
