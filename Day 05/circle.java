
import java.util.ArrayList;

abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double l, double w) {
        super("Rectangle");
        length = l;
        width = w;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double b, double h) {
        super("Triangle");
        base = b;
        height = h;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 5));
        shapes.add(new Triangle(8, 6));

        Shape largest = shapes.get(0);

        for (Shape s : shapes) {
            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > largest.area()) {
                largest = s;
            }
        }

        System.out.println("\nLargest Shape: " + largest.name);
        System.out.println("Largest Area: " + largest.area());
    }
}
