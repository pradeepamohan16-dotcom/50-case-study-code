class RemoveDuplicates {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4, 4, 5};
        int n = a.length;

        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate)
                System.out.print(a[i] + " ");
        }
    }
}