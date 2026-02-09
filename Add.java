class Add {
    int sum(int a, int b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Add obj = new Add();
        System.out.print(obj.sum(10, 20) + " ");
        System.out.print(obj.sum(1, 2, 3));
    }
}