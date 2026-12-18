
class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }

        int[] freq = new int[max + 1];

        for (int i = 0; i < nums.length; i++) {
            freq[nums[i]] += nums[i];
        }

        int prev = freq[0];
        int prev2 = 0;

        for (int i = 1; i <= max; i++) {
            int take = freq[i] + prev2;
            int notTake = prev;

            int curi = Math.max(take, notTake);

            prev2 = prev;
            prev = curi;
        }

        return prev;
    }
}
