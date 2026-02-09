class HighestNumber {
    public static void main(String[] args) {
        int a = 10, b = 25, c = 15;

        if (a >= b && a >= c)
            System.out.print(a + " is Highest");
        else if (b >= a && b >= c)
            System.out.print(b + " is Highest");
        else
            System.out.print(c + " is Highest");
    }
}