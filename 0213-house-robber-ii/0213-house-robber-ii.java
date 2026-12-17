
class Solution {

    int adj(int[] num) {
        int n = num.length;

        int prev = num[0];
        int prev2 = 0;

        for(int i = 1; i < n; i++) {
            int take = num[i];

            if(i > 1)
                take += prev2;

            int nottake = prev;

            int curi = Math.max(take, nottake);

            prev2 = prev;
            prev = curi;
        }

        return prev;
    }

    public int rob(int[] nums) {

        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();

        int n = nums.length;

        if(n == 1)
            return nums[0];

        for(int i = 0; i < n; i++) {
            if(i != 0)
                a.add(nums[i]);

            if(i != n-1)
                b.add(nums[i]);
        }

        int[] arr1 = new int[a.size()];
        int[] arr2 = new int[b.size()];

        for(int i = 0; i < a.size(); i++)
            arr1[i] = a.get(i);

        for(int i = 0; i < b.size(); i++)
            arr2[i] = b.get(i);

        return Math.max(adj(arr1), adj(arr2));
    }
}
