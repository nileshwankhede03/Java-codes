import java.io.FileNotFoundException;
import java.io.IOException;

// जेव्हा एखादी Subclass तिच्या Parent class मधील throws declare केलेली method override करते, तेव्हा Subclass ला नवीन किंवा अधिक मोठा (broader) Checked Exception declare करता येत नाही.

// Subclass कडे तीन पर्याय असतात:
// 1. Parent method मध्ये जो exception declare केला आहे, तोच exception declare करू शकते.
// 2. त्या exception पेक्षा छोटा (narrower) म्हणजेच त्याचा subclass exception declare करू शकते.
// 3. throws clause पूर्णपणे काढून टाकू शकते.

class DataLoader {
    void load() throws IOException {
        // ...
    }
}

class StrictFileLoader extends DataLoader {
    @Override
    void load() throws FileNotFoundException { // narrower, allowed
        // ...
    }
}

class RelaxedLoader extends DataLoader {
    @Override
    void load() { // no throws at all, also allowed
        // ...
    }
}

// class BrokenLoader extends DataLoader {
// @Override
// void load() throws java.sql.SQLException { } // compile error, broader and
// unrelated
// }