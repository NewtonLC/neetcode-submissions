class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        /*
        in: int[], all unique nums
        out: int[][], all combinations of numbers in the input that sum to target.

        con:
        - the same number can be chosen an unlimited number of times.
        - two combinations are the same if the frequency of each chosen number is the same

        edge/ex:
        - nums = {0}, target = 1 --> []
        - nums = {2,5,6,9}, target = 9 --> [[2,2,5],[9]]

        plan:
        - Brute Force: Sum together every possible combination of numbers as it approaches target.

        - Backtracking (Recursion):
        - base case: if total == target, then add the combination to the list and return
        - recursive case: 
            - Looping through the remaining numbers in the list...
            - If the would-be sum is larger, break.
            - Otherwise, add that number to the list and re-call.
        - Note: Sorting would also guarantee that we'd count the numbers in order, so that breaking works.

        */
        res = new ArrayList<>();
        Arrays.sort(nums);

        dfs(0, new ArrayList<>(), 0, nums, target);
        return res;
    }

    private void dfs(int i, List<Integer> curr, int total, int[] nums, int target){
        if (total == target){
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int j = i;j < nums.length;j++){
            if (total + nums[j] > target){
                return;
            }
            curr.add(nums[j]);
            dfs(j, curr, total + nums[j], nums, target);
            curr.remove(curr.size() - 1);
        }
    }
}
