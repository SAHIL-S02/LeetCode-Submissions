import java.util.*;

class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Count frequency of each factor
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Calculate number of free items for each factor
        int[] gain = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            int count = 0;

            for (int j = i; j <= n; j += i) {
                count += freq[j];
            }

            gain[i] = count - 1;
        }

        // Sort items by price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        int minPrice = items[0][1];

        long remaining = budget;
        long answer = 0;

        // Buy value-2 items first
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // Two cheapest individual items are better
            if (2L * minPrice <= price) {
                break;
            }

            // Maximum boosted copies we can purchase
            long take = Math.min(
                (long) gain[factor],
                remaining / price
            );

            remaining -= take * price;

            answer += take * 2;
        }

        // Spend remaining budget on cheapest items
        answer += remaining / minPrice;

        return (int) answer;
    }
}