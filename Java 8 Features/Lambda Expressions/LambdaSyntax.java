
/*
*Lambda Syntax: (params) -> body
Lambda Expression चे मुख्यतः तीन भाग असतात:
1. Parameter List: Method ला कोणते Parameters द्यायचे आहेत.
2. Arrow Operator (->): Parameters आणि Body यांना जोडतो.
3. Body: प्रत्यक्षात Execute होणारा Logic.

IMPORTANT
1. Parameter List मध्ये कितीही Parameters असू शकतात.
A. कोणताही Parameter नाही    () -> System.out.println("no parameters");
B. एक Parameter     x -> x * x;
C. दोन किंवा अधिक Parameters (x, y) -> x + y;

2. Parameter Data Type
Lambda Expression मध्ये Parameter चे Data Type लिहिणे आवश्यक नसते.
कारण Compiler Context वरून Data Type स्वतः समजून घेतो. याला Type Inference म्हणतात.

(x, y) -> x + y;
आपण Data Type स्पष्टपणे देखील लिहू शकतो:
(int x, int y) -> x + y;

Expression Body vs Block Body
Expression Body	            Block Body
एक Expression	            एक किंवा अधिक Statements
{ } नसतात	                { } असतात
return लिहावे लागत नाही	        Value Return करायची असल्यास return आवश्यक
छोट्या Logic साठी	            मोठ्या Logic साठी
*/

public class LambdaSyntax {
    public static void main(String[] args) {
        // () -> System.out.println("no parameters")

        // x -> x * x

        // (x, y) -> x + y

        // (int x, int y) -> x + y

        // (x, y) -> {
        //     int sum = x + y;
        //     return sum;
        // }
    }
}
