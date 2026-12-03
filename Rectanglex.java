
public class Rectanglex {

    // Q2(a): A constructor is a special method used
    // to initialize an object.
    // It has the same name as the class.
    // It does not have a return type.

    double width;
    double height;

    // Q2(b): Default constructor
    // It sets the default width and height to 1.
    Rectanglex() {
        this(1, 1);
    }

    // Constructor overloading:
    // Different constructors have different parameters.
    Rectanglex(double side) {
        this(side, side);
    }

    Rectanglex(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Q2(c): Method to calculate rectangle area.
    // Area = width * height
    double area() {
        return width * height;
    }

    // Method to calculate perimeter.
    // Perimeter = 2 * (width + height)
    double perimeter() {
        return 2 * (width + height);
    }

    // Method overloading:
    // Same method name with different parameters.
    void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    void scale(double fx, double fy) {
        width = width * fx;
        height = height * fy;
    }

    public static void main(String[] args) {

        Rectanglex rectangle = new Rectanglex(5, 4);

        System.out.println("Area: " + rectangle.area());
        System.out.println("Perimeter: " + rectangle.perimeter());

        rectangle.scale(2);

        System.out.println("New Area: " + rectangle.area());
    }
}
