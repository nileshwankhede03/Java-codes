/*

समजा, आपल्याला एखादे छोटे Task नवीन Thread मध्ये Execute करायचे आहे.

Java मध्ये Runnable हा एक Interface आहे. यामध्ये run() नावाची एकच Method असते.
- run() Method ला कोणतेही Arguments नसतात.
- या Method मधून कोणतीही Value Return होत नाही.
Java 8 येण्यापूर्वी Runnable Interface चे Implementation देण्यासाठी आपल्याला Anonymous Inner Class लिहावी लागत होती.

त्यासाठी खालील गोष्टी लिहाव्या लागत होत्या:
1. new Keyword.
2. Interface चे नाव (Runnable).
3. Class Body सुरू करण्यासाठी { }.
4. @Override Annotation.
5. पूर्ण Method Signature (public void run()).
6. प्रत्यक्ष Logic.
7. Method आणि Class बंद करण्यासाठी दोन Closing Braces.
म्हणजेच, प्रत्यक्षात आपल्याला फक्त एकच ओळ Logic लिहायचा आहे, पण त्यासाठी एवढा सगळा अतिरिक्त कोड लिहावा लागत होता.
Example: Anonymous Inner Class (Before Java 8)
Runnable task = new Runnable() {
    @Override
    public void run() {
        System.out.println("Running task in a new thread");
    }
};

new Thread(task).start();
हा कोड समजून घेऊया
- Runnable task → Runnable Interface चा Reference तयार केला.
- new Runnable() → Runnable चे Anonymous Inner Class वापरून Implementation दिले.
- @Override → Interface मधील run() Method Override केली.
- public void run() → Thread मध्ये Execute होणारी Method.
- System.out.println() → प्रत्यक्षात Execute होणारे Logic.
- new Thread(task).start() → नवीन Thread तयार करून Start केला.
मुख्य समस्या काय होती?
वरील कोडमध्ये प्रत्यक्ष काम करणारी ओळ फक्त एकच आहे:
System.out.println("Running task in a new thread");
बाकीचा सर्व कोड हा Java ची Syntax पूर्ण करण्यासाठी लिहावा लागत होता.

*उदाहरणार्थ:
- class ची रचना
- Method Signature
- @Override Annotation
- Opening आणि Closing Braces
या सर्व गोष्टींना Ceremony (अतिरिक्त Syntax) असे म्हणता येते.

थोडक्यात: Anonymous Inner Class मध्ये अनेक ओळी लिहाव्या लागत होत्या, जरी आपल्याला प्रत्यक्षात फक्त एकच छोटा Logic Execute करायचा असला तरी.
याच समस्येवर उपाय म्हणून Java 8 मध्ये Lambda Expression आणले गेले.
*/

public class TheProblemLambdasSolve {
    public static void main(String[] args) {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running task in a new thread");
            }
        };

        new Thread(task).start();
    }
}
