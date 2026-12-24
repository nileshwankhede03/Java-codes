// कारण काही situations मध्ये:

// "पहिल्यांदा काम करा, मग decide करा पुन्हा करायचे का."
public class BasicDoWhile {
    public static void main(String[] args) {
        int i = 10;

        // do-while मध्ये condition शेवटी आहे.

        // Step 1:
        // Body first execute होईल.

        // Print → 10

        do {
            System.out.println(i);

        } while (i < 5);

        // Step 2:
        // आता condition check होईल.

        // i = 10

        // 10 < 5
        // false

        // Condition false असल्यामुळे
        // Loop पुन्हा repeat होणार नाही.

        // पण body आधीच 1 वेळ execute झाली आहे.
    }
}
