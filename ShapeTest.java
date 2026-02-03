import java.util.Scanner;
class Shape {
    void area() {
        System.out.println("Area not defined");
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    void area() {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}
class Rectangle extends Shape {
    double length, breadth;
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    void area() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}
public class ShapeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose Shape:");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        int choice = sc.nextInt();
        Shape s;
        if (choice == 1) {
            System.out.print("Enter radius: ");
            double r = sc.nextDouble();
            s = new Circle(r);
        } else {
            System.out.print("Enter length: ");
            double l = sc.nextDouble();
            System.out.print("Enter breadth: ");
            double b = sc.nextDouble();
            s = new Rectangle(l, b);
        }
        s.area();
    }
}

