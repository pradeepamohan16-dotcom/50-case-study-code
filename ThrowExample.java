class ThrowExample {
    public static void main(String[] args) {
        int balance = 500;

        if (balance < 1000) {
            throw new ArithmeticException("Insufficient Balance");
        }

        System.out.print("Transaction Successful");
    }
}