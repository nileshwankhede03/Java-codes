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

*/