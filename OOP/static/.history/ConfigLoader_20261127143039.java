import java.util.*;
// Static Blocks – One-Time Initialization (एकदाच Execution होणारा Block)

public class ConfigLoader {
    Map<String, String> settings = new HashMap<>();

    static {
        settings.put("environment", "production");
        settings.put("version", "1.0");
        System.out.println("Configuration loaded once, at class load time");
    }
}

/*
 * Static Blocks – One-Time Initialization (एकदाच Execution होणारा Block)
 * Static Block म्हणजे असा block ज्याच्या सुरुवातीला static keyword लिहितो आणि
 * त्यानंतर { } मध्ये code लिहितो. यामध्ये कोणतेही method name नसते.
 * 
 * Static Block हा class load होताना फक्त एकदाच execute होतो.
 * 
 * म्हणजेच:
 * - Class load झाल्यावर Static Block execute होतो.
 * - Class चा कोणताही object create होण्यापूर्वी तो execute होतो.
 * - कोणतीही static method call होण्यापूर्वी तो execute होतो.
 * - एकदा execute झाल्यानंतर तो पुन्हा execute होत नाही.
 * Static Block का वापरतात?
 * 
 * जेव्हा आपल्याला class मधील static variables initialize करण्यासाठी साध्या
 * assignment पेक्षा जास्त logic लिहायचे असते, तेव्हा Static Block वापरतो.
 * 
 * उदाहरणार्थ:
 * - Collection मध्ये multiple values add करणे.
 * - Application सुरू होताना configuration load करणे.
 * - Startup वेळी काही validations perform करणे.
 * एका class मध्ये आपण multiple Static Blocks देखील लिहू शकतो. ते ज्या क्रमाने
 * लिहिलेले असतात त्याच क्रमाने execute होतात.
 * 
 * पण सामान्यतः एकच Static Block पुरेसा असतो.
 * 
 * लक्षात ठेवा:**
 * 
 * static block = Class initialization च्या वेळी एकदाच execute होतो.
 * 
 * Constructor = प्रत्येक नवीन object तयार होताना execute होतो.
 */