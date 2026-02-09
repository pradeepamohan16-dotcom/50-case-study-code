interface Payment {
    void pay();
}

class GooglePay implements Payment {
    public void pay() {
        System.out.println("Payment using Google Pay");
    }
}

class PhonePe implements Payment {
    public void pay() {
        System.out.println("Payment using PhonePe");
    }

    public static void main(String[] args) {
        Payment p = new GooglePay();
        p.pay();

        p = new PhonePe();
        p.pay();
    }
}