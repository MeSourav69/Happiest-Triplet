import java.util.*;

class Solution {
    int[] smallestDiff(int a[], int b[], int c[]) {
        Arrays.sort(a);
        Arrays.sort(b);
        Arrays.sort(c);

        int i = 0, j = 0, k = 0;
        int diff = Integer.MAX_VALUE;
        int sum = Integer.MAX_VALUE;
        int x = 0, y = 0, z = 0;

        while (i < a.length && j < b.length && k < c.length) {
            int minVal = Math.min(a[i], Math.min(b[j], c[k]));
            int maxVal = Math.max(a[i], Math.max(b[j], c[k]));
            int currDiff = maxVal - minVal;
            int currSum = a[i] + b[j] + c[k];

            if (currDiff < diff || (currDiff == diff && currSum < sum)) {
                diff = currDiff;
                sum = currSum;
                x = a[i];
                y = b[j];
                z = c[k];
            }

            if (minVal == a[i]) i++;
            else if (minVal == b[j]) j++;
            else k++;
        }

        int[] res = new int[]{x, y, z};
        Arrays.sort(res);
        return new int[]{res[2], res[1], res[0]};
    }
}
