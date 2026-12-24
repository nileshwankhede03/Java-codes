
public class RuntimeTypeDemo {
    public static <T> T createInstance(Class<T> clazz) throws ReflectiveOperationException {
        return clazz.getDeclaredConstructor().newInstance();
    }

    public static void main(String[] args) {
        try {
            String obj = createInstance(String.class);
            System.out.println(obj);
        } catch (ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
}

/*
 * लक्षात ठेवा
 * - Java Generic मध्ये Type Erasure मुळे Runtime वर T ची माहिती उपलब्ध नसते.
 * - Runtime Type Information आवश्यक असल्यास Class<T> Token Pass करू शकतो.
 * - Reflection च्या मदतीने Runtime वर Object तयार करू शकतो.
 * - getDeclaredConstructor().newInstance() वापरणे हा एक पर्यायी मार्ग आहे.
 * - Reflection मुळे काही Compile-Time Checks टाळले जाऊ शकतात.
 * 
 * एका वाक्यात: Generic मध्ये Runtime वर कोणत्या Type चा Object तयार करायचा आहे
 * हे Java ला सांगण्यासाठी आपण Class<T> Token वापरतो.
 */
