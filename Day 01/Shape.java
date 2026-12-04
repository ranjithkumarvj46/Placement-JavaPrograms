class Shape {
    void draw() {
        System.out.println("Shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Circle");
    }
}

class Square extends Shape {
    void draw() {
        System.out.println("Square");
    }
}

class Renderer {

    void draw(Shape s) {
        System.out.println("Shape method");
    }

    void draw(Circle c) {
        System.out.println("Circle method");
    }

    void draw(Square s) {
        System.out.println("Square method");
    }

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape s = new Circle();

        r.draw(s); // Shape method

        s.draw();  // Circle (overriding)
    }
}