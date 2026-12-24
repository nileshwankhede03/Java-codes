// 1. throws Clause (used only in CHEKCED EXCEPTION)

// throws clause हे method च्या signature मध्ये लिहिले जाते. ते parameter list नंतर आणि method body च्या opening curly brace { च्या आधी लिहिले जाते.

// Syntax:
// returnType methodName(parameters) throws ExceptionType {
//     method body
// }


// throws clause मध्ये अशा checked exception चा उल्लेख केला जातो, जो method च्या स्वतःच्या code मधून बाहेर propagate होऊ शकतो.

// असे दोन प्रकारे होऊ शकते:
// 1. Directly Exception Throw करणे: Method स्वतः exception throw करते.
// 2. Another Method ला Call करणे: Method दुसऱ्या अशा method ला call करते जी exception throw करू शकते, पण ती exception स्वतःच्या try-catch ने handle करत नाही.
// म्हणजेच, throws वापरून method आपल्या caller ला आधीच सांगते की, "माझ्याकडून हा exception येऊ शकतो, त्यामुळे त्याला handle करण्याची जबाबदारी तुमची आहे."

