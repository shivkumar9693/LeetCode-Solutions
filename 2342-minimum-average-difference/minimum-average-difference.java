class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        
        // Use long to prevent integer overflow on large inputs
        long[] pre = new long[n];
        pre[0] = nums[0];
        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }

        long[] suf = new long[n];
        suf[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suf[i] = suf[i + 1] + nums[i];
        }

        long mini = Long.MAX_VALUE;
        int ansIndex = 0;

        for (int i = 0; i < n; i++) {
            long leftAvg = pre[i] / (i + 1);
            // When i == n - 1, there are 0 elements on the right, so rightAvg is 0
            long rightAvg = (i == n - 1) ? 0 : suf[i + 1] / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            // Use strictly less (<) to keep the smallest index on ties
            if (diff < mini) {
                mini = diff;
                ansIndex = i;
            }
        }

        return ansIndex;
    }
}
