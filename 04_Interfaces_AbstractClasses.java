// Experiment 4: Interfaces and abstract classes
interface Printable {
    void print();
}

abstract class Shape {
    abstract void area();

    void display() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape implements Printable {
    double radius = 5;

    public void print() {
        System.out.println("Printing circle");
    }

    void area() {
        System.out.println("Area of circle = " + (3.14 * radius * radius));
    }
}

class InterfacesAbstractClasses {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.display();
        c.area();
        c.print();
    }
}
