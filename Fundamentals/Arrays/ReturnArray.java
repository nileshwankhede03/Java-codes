
/*
एखादी Method इतर कोणत्याही Data Type प्रमाणेच Array सुद्धा Return करू शकते. 

त्यासाठी Method चा Return Type हा Array Type म्हणून Declare करावा लागतो आणि return Statement वापरून एखाद्या Array चा Reference Return करावा लागतो.

हा Array नवीन तयार केलेला असू शकतो किंवा Method ला आधी दिलेला Array सुद्धा असू शकतो.
*/

public class ReturnArray {
    public static int[] createRange(int n) {
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = i;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] range = createRange(5); // {0, 1, 2, 3, 4}

        for (int value : range) {
            System.out.print(value + " ");
        }

        System.out.println();
    }
}
