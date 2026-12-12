
import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        // Step 1: Sort the array
        int[] arr = nums.clone();
        Arrays.sort(arr);

        // Step 2: Find the two largest absolute values
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        // Step 3: Replace one element with +/- 100000
        long replaceProduct = max1 * max2 * 100000L;

        // Step 4: If there are exactly 3 elements
        if (n == 3) {
            return replaceProduct;
        }

        // Step 5: Find maximum original product of 3 elements
        long product1 = (long) arr[n-1] * arr[n-2] * arr[n-3];

        long product2 = (long) arr[0] * arr[1] * arr[n-1];

        long originalProduct = Math.max(product1, product2);

        // Step 6: Return maximum answer
        return Math.max(replaceProduct, originalProduct);
    }
}
