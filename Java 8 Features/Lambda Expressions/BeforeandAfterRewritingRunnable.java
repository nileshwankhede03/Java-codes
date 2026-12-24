public class BeforeandAfterRewritingRunnable {
    public static void main(String[] args) {
        // before: anonymous inner class
        Runnable task = new Runnable() {
            @Override
            public void run(){
                System.out.println("Running task in a new thread");
            }
        };

        Runnable task2 = () -> System.out.println("Running task in a new thread");

        new Thread(task2).start();
    }
}
// Anonymous Inner Class	                     Lambda Expression
// new Runnable() लिहावे लागते.                      	() वापरतो.
// @Override लिहावे लागते.	                        आवश्यक नाही.
// public void run() लिहावे लागते.               	Method Signature लिहावी लागत नाही.
// { } वापरावे लागतात.	                            Single Expression असल्यामुळे गरज नाही.
// जास्त कोड लिहावा लागतो.	                        कमी कोडमध्ये काम होते.