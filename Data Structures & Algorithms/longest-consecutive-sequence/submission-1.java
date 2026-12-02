class Solution {
    public int longestConsecutive(int[] nums) {
        /*
        in: int[] nums, unsorted integers
        out: int --> length of the longest sequence of elements found in nums (1,2,3) (3,1,2)

        con:
        - Algorithm must be O(n) time --> no sorting algorithms, O(n) space
        - Elements are not consecutive
        - Duplicate numbers do not count / should be ignored

        plan:
        - Use a HashSet
        - How do we find the longest sequence?
        - {3,4,2,1} --> {4}, set.contains(3), set.contains(2), set.contains(1), set.contains(0)
        - Iterate down from the sequence to find the full length.
        - {3}, set.contains(4)? --> continue
        - O(n) time, O(n) space
        */

        HashSet<Integer> hash = new HashSet<>();

        for (int num : nums){
            hash.add(num);
        }

        int maxLength = 0;
        for (int num : hash){
            //Iterate up
            if (hash.contains(num+1)) {
                continue;
            }
            //Iterate down loop
            int currNum = num;
            int currLength = 1;
            while (hash.contains(currNum-1)){
                currNum--;
                currLength++;
            }
            maxLength = Math.max(maxLength,currLength);
        }
        return maxLength;
    }
}
