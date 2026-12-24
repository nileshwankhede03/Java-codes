// Constructor हा Class चा Special Member आहे.
// तो Object तयार होताना Automatically Execute होतो.
// त्याचे नाव Class च्या नावासारखेच असते.
// Constructor ला कोणताही Return Type नसतो.
// त्याचा मुख्य उद्देश Object ची Initial State सेट करणे हा आहे.

class Rectangle {
    int width;
    int height;

    Rectangle() {
        System.out.println("A new Rectangle object is being created");
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
    }
}