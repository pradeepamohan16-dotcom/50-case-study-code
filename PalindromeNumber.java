class PalindromeNumber {
    public static void main(String[] args) {
        int num = 121, rev = 0, temp = num;

        while (num > 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }

        if (temp == rev)
            System.out.print("Valid Security Code");
        else
            System.out.print("Invalid Security Code");
    }
}