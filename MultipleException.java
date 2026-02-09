class MultipleException {
    public static void main(String[] args) {
        try {
            int a = 10 / 0;
            int[] arr = new int[3];
            arr[5] = 100;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception Occurred");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Error");
        }
    }
}