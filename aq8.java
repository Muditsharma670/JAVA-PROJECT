// Parent class ka naam badal kar 'Shape' kar diya taaki conflict na ho
class Shape {
    int length;
    int breadth;

    void setDimensions(int l, int b) {
        length = l;
        breadth = b;
    }
}

// Child Class (Rectangle) inheriting from Shape
class Rectangle extends Shape {
    int calculateArea() {
        return length * breadth;
    }

    void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area of Rectangle: " + calculateArea());
    }
}

// Is class ka naam file name (aq8.java) se match hona chahiye
public class aq8 {
    public static void main(String[] args) {
        System.out.println("ER BY mudit sharma  24EARCS096");

        // Creating object of Child Class
        Rectangle rect = new Rectangle();

        // Accessing Parent Class method using Child Class object
        rect.setDimensions(10, 5);

        // Display results
        rect.display();
    }
}