
public class Topic1 {
    public static void main(String[] args) {
        String word = "hello";
        System.out.println(word.length()); // 5
        System.out.println(word.charAt(0)); // h
        System.out.println(word.charAt(4)); // o
        // word.charAt(5); // throws StringIndexOutOfBoundsException
    }
}

/*
 * length() — String मधील Characters ची संख्या मोजतो.
 * charAt() — ठरावीक Index वरील Character देतो.
 * substring() — String मधील काही भाग काढतो.
 * indexOf() — Character किंवा Text चा पहिला Index शोधतो.
 * contains() — Text मध्ये एखादा भाग आहे का ते तपासतो.
 * toUpperCase() — अक्षरे Capital करतो.
 * toLowerCase() — अक्षरे Small करतो.
 * trim() — सुरुवातीचे आणि शेवटचे Spaces काढतो.
 * strip() — सुरुवातीचे आणि शेवटचे Unicode whitespace काढतो.
 * replace() — Character किंवा Text बदलतो.
 * split() - String चे अनेक भाग करतो.
 * 
 * Whitespace चे प्रकार
 * Character नाव Example
 * " " Space "Hello World"
 * \t Tab "Hello\tWorld"
 * \n Newline "Hello\nWorld"
 * \r Carriage Return Text च्या सुरुवातीच्या स्थितीकडे जाणे
 */
