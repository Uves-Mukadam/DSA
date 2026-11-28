class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            freq[items[i][0]]++;
            minPrice = Math.min(minPrice, items[i][1]);
        }

        for (int i = 1; i <= n; i++) {
            for (int j = i * 2; j <= n; j += i) {
                freq[i] += freq[j];
            }
        }

        int[][] arr = new int[n][2];
        int size = 0;

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            int free = freq[factor] - 1;

            if (free > 0 && (long) price < 2L * minPrice) {
                arr[size][0] = price;
                arr[size][1] = free;
                size++;
            }
        }

        Arrays.sort(arr, 0, size, (a, b) -> Integer.compare(a[0], b[0]));

        long ans = 0;
        long remaining = budget;

        for (int i = 0; i < size; i++) {
            long price = arr[i][0];
            long count = arr[i][1];

            long take = Math.min(count, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}