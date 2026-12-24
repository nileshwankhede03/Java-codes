
// जेव्हा एखाद्या class मधील instance variable (Field) आणि constructor किंवा method मधील parameter यांचे नाव सारखे असते, तेव्हा त्या परिस्थितीला Name Shadowing म्हणतात.

public class Rectangle {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width; // this.width is the field, width is the parameter
        this.height = height;
    }

    public static void main(String[] args) {

    }
}
