public class FlagDemoX {
    public static void main(String[] args) {
        boolean verbose = false;
        String name = "";

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--verbose")) {
                verbose = true;
            } else if (args[i].equals("--name") && i + 1 < args.length) {
                name = args[i + 1];
                i++;
            }
        }

        if (verbose) {
            System.out.println("Verbose mode is on");
        }
        System.out.println("Hello, " + name + "!");
    }
}
