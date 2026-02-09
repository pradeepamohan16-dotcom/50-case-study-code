class MaxInArray {
    public static void main(String[] args) {
        int[] a = {10, 45, 23, 89, 34};
        int max = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] > max)
                max = a[i];
        }

        System.out.print("Maximum = " + max);
    }
}