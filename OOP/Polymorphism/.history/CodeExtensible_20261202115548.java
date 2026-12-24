public class CodeExtensible {
    // Brittle alternative: checking types explicitly
    void printAreaBrittle(Object shape){
        if(shape instanceof Circle){
            Circle c = (Circle) shape;
            
        }
    }
}
