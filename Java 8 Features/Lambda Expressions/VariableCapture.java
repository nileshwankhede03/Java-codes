public class VariableCapture {
    public static void main(String[] args) {
        /*
         * 1. Variable Capture म्हणजे काय?
         * Lambda Expression च्या बाहेर Declare केलेले Variables आपण Lambda च्या आत
         * वापरू शकतो. या प्रक्रियेला Variable Capture म्हणतात.
         * 
         * Effectively Final म्हणजे काय?
         * Effectively Final म्हणजे असा Variable ज्याला Value फक्त एकदाच Assign केली
         * जाते आणि त्यानंतर त्याची Value पुन्हा Change किंवा Reassign केली जात नाही.
         */

        int threshold = 10;
        // threshold = 20;

        Runnable printer = () -> System.out.println("Threshold : " + threshold);

        printer.run();
        // Threshold : 10
    }
}
