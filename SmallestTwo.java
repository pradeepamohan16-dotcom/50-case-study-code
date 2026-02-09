class SmallestTwo {
    public static void main(String[] args) {
        int[] a = {12, 5, 8, 3, 10};
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 0; i < a.length; i++) {
            if (a[i] < first) {
                second = first;
                first = a[i];
            } else if (a[i] < second && a[i] != first) {
                second = a[i];
            }
        }

        System.out.print("Smallest = " + first + ", Second Smallest = " + second);
    }
}