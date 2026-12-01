class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
        in: int[] nums, int k
        out: int[] --> contains the k most frequent elements in nums.

        con:
        - answer is always unique
        - output can be returned in any order

        edge/ex:
        - nums = [0], k = 1 --> [0]
        - nums = [1,2,2,3,3,3], k = 2 --> [2,3]

        plan:
        - Brute Force:
        - start with an int[] the size of k.
        - Loop through nums one by one, getting the most frequent element.
        - O(n^k) time, O(1) space

        - Frequency Map?
        - Use a map<int,int> --> Store num, frequency.
        - nums.length == 6, any number cannot appear more than 6 times.
        - How often did each number in nums appear, from 1-6? --> int[][].length == 6
            - [[1],[2],[3],[],[],[]]
            - k = 2, iterate backwards in this array until we find k different elements.
            - return the k different elements.
        - O(n) time, O(n) space
        */

        HashMap<Integer, Integer> freqMap = new HashMap<Integer, Integer>();

        for (int num : nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length+1];

        for (int i = 0;i < buckets.length;i++){
            buckets[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            buckets[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int idx = 0;
        for (int i = buckets.length - 1;i > 0 && idx < k;i--){
            for (int n : buckets[i]){
                res[idx] = n;
                idx++;
                if (idx == k){
                    return res;
                }
            }
        }
        return res;
    }
}
