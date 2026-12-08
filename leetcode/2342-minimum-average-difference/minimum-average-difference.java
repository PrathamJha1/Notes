class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n];
        long[] suff = new long[n];

        // 1. Build prefix sum (inclusive of index i)
        pre[0] = nums[0];
        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }

        // 2. Build suffix sum (strictly AFTER index i)
        // suff[n - 1] remains 0 because there are no elements after the last index
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = suff[i + 1] + nums[i + 1];
        }

        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            long preAvg = pre[i] / (i + 1);
            // Avoid division by zero at the last index
            long suffAvg = (i == n - 1) ? 0 : suff[i] / (n - i - 1);

            long diff = Math.abs(preAvg - suffAvg);
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
