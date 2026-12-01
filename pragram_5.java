class Shape {
    public void draw() {
        System.out.println("Drawing a shape...");
    }

    public void erase() {
        System.out.println("Erasing a shape...");
    }
}

// Circle subclass
class Circle extends Shape {
    public void draw() {
        System.out.println("Drawing a circle...");
    }

    public void erase() {
        System.out.println("Erasing a circle...");
    }
}

// Triangle subclass
class Triangle extends Shape {
    public void draw() {
        System.out.println("Drawing a triangle...");
    }

    public void erase() {
        System.out.println("Erasing a triangle...");
    }
}

// Square subclass
class Square extends Shape {
    public void draw() {
        System.out.println("Drawing a square...");
    }

    public void erase() {
        System.out.println("Erasing a square...");
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        // Create instances of different shapes
        Shape shape1 = new Circle();
        Shape shape2 = new Triangle();
        Shape shape3 = new Square();

        // Demonstrate polymorphism by calling draw and erase methods
        shape1.draw();
        shape1.erase();

        shape2.draw();
        shape2.erase();

        shape3.draw();
        shape3.erase();
    }
}
