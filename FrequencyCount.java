class FrequencyCount {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 1, 4};
        int n = a.length;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            int count = 1;
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    visited[j] = true;
                    count++;
                }
            }

            System.out.println(a[i] + " -> " + count);
        }
    }
}