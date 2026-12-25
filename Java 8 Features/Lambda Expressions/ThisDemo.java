public class ThisDemo {
    private final String queue = "billing";

    void show() {
        Runnable fromLambda = () -> System.out.println("Lambda sees: " + this.queue);

        Runnable fromAnonymous = new Runnable() {
            // this inner class has a queue of its own, and its own this
            private final String queue = "shadowed";

            @Override
            public void run() {
                System.out.println("aonymous sees: " + this.queue);
                System.out.println("and the outer one is: " + ThisDemo.this.queue);
            }
        };

        fromLambda.run();
        fromAnonymous.run();
    }

    public static void main(String[] args) {
        new ThisDemo().show();
    }
}
/*
nileshbhausahebwankhede@Nileshs-MacBook-Air Lambda Expressions % javac ThisDemo.java
nileshbhausahebwankhede@Nileshs-MacBook-Air Lambda Expressions % javap -p ThisDemo
Compiled from "ThisDemo.java"

        public class ThisDemo 
        {
            private final java.lang.String queue;
            public ThisDemo();
            void show();
            public static void main(java.lang.String[]);
            private void lambda$show$0();
        }
*/