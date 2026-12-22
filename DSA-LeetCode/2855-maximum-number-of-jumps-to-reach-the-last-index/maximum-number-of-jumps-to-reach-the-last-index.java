import java.util.Arrays;

class Solution {
    public int maximumJumps(int[] nums, int target) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -2); // -2 = unvisited, -1 = impossible

        return helper(nums, dp, 0, target);
    }

    int helper(int[] arr, int[] dp, int i, int k) {
        if (i == arr.length - 1) return 0;
        if (dp[i] != -2) return dp[i];

        int ans = -1;

        for (int j = i + 1; j < arr.length; j++) {
            if (Math.abs((long) arr[j] - arr[i]) <= k) {
                int next = helper(arr, dp, j, k);
                if (next != -1) {
                    ans = Math.max(ans, 1 + next);
                }
            }
        }

        return dp[i] = ans;
    }
}
