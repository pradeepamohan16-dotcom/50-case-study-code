class Interest {
    int p = 1000;
    int t = 2;
    int r = 5;

    void calculate() {
        int si = (p * t * r) / 100;
        System.out.print("Simple Interest = " + si);
    }

    public static void main(String[] args) {
        Interest obj = new Interest();
        obj.calculate();
    }
}