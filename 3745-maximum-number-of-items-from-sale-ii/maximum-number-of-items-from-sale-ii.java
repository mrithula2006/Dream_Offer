
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] count = freq.clone();

        for (int i = 1; i <= maxFactor; i++) {
            for (int j = i * 2; j <= maxFactor; j += i) {
                count[i] += freq[j];
            }
        }

     
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long answer = 0;

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

        
            if (price >= 2L * minPrice) {
                break;
            }

            int freeCount = count[factor] - 1;

            if (freeCount <= 0) {
                continue;
            }

            long buy = Math.min(freeCount, remaining / price);

            remaining -= buy * price;
            answer += buy * 2;
        }

        
        answer += remaining / minPrice;

        return (int) answer;
    }
}
