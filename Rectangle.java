abstract class Shape {
    abstract void area();
}

class Rectangle extends Shape {
    void area() {
        int l = 5, b = 4;
        System.out.print("Area = " + (l * b));
    }

    public static void main(String[] args) {
        Shape s = new Rectangle();
        s.area();
    }
}