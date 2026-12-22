
    class Solution {
    HashMap<Integer, Integer> map = new HashMap<>();

    public boolean canCross(int[] arr) {
        if (arr.length < 2 || arr[1] != 1) return false; // Fix 2: first jump must be 1
        map.clear();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], i);
        }

        int[][] dp = new int[arr.length][arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        return helper(arr, dp, 1, 1);
    }

    boolean helper(int[] arr, int[][] dp, int i, int k) {
        if (i == arr.length - 1) return true;
        if (dp[i][k] != -1) return dp[i][k] == 1;

        int[] nums = new int[]{k - 1, k, k + 1};
        for (int j = 0; j < 3; j++) {
            if (nums[j] <= 0) continue; // Fix 1: jump must be strictly forward (> 0)
            int val = arr[i] + nums[j];
            int index = map.getOrDefault(val, -1);
            if (index == -1) continue;
            if (index == arr.length - 1) return true;

            if (helper(arr, dp, index, nums[j])) {
                dp[i][k] = 1;
                return true;
            }
        }
        dp[i][k] = 0;
        return false;
    }
}


    

