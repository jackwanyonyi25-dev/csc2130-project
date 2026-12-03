interface Shape {
    double calculatorArea();

    void display();
}

class Rectangle implements Shape {
    private double length;
    private double width;

    public double getLength() {
        return length;

    }

    public void setLength(double l) {
        length = l;

    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double w) {
        width = w;
    }

    public double calculateArea() {
        return length * width;
    }

    public void display() {
        System.out.print("\nLength: " + getLength() + "\nWidth: " + getWidth() + "\nArea: " + calculateArea());

    }
}

public class main {

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.setLength(10);
        r1.setWidth(5);
        r1.display();
    }
}