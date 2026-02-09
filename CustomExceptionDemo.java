class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class CustomExceptionDemo {
    public static void main(String[] args) {
        int age = 15;

        try {
            if (age < 18)
                throw new InvalidAgeException("Not eligible to vote");
            else
                System.out.print("Eligible to vote");
        } catch (InvalidAgeException e) {
            System.out.print(e.getMessage());
        }
    }
}