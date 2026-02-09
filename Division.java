class Division {
    public static void main(String[] args) {
        int a = 10, b = 0;

        try {
            int c = a / b;
            System.out.print("Result = " + c);
        } catch (ArithmeticException e) {
            System.out.print("Cannot divide by zero");
        }
    }
}