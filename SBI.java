class Bank {
    void interest() {
        System.out.println("Bank Interest");
    }
}

class SBI extends Bank {
    void interest() {
        System.out.println("SBI Interest Rate is 6%");
    }

    public static void main(String[] args) {
        Bank b = new SBI(); // runtime polymorphism
        b.interest();
    }
}