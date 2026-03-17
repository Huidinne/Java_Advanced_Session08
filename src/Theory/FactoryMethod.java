package Theory;

import java.awt.*;

public class FactoryMethod {
    public static Shape create(String type){
        switch (type){
            case "Circle":
                return new Circle();
            case "Triangle":
                return new Triangle();
            default:
                throw new IllegalArgumentException("Unknown shape type: " + type);
        }
    }

    public static void main(String[] args) {
        Shape shape = FactoryMethod.create("Circle");
        shape.draw();
    }
}

interface Shape {
    void draw();
}
class Circle implements Shape {
    @Override
    public void draw() {}
}

class Triangle implements Shape {
    @Override
    public void draw() {}
}