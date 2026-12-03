class Solution {
    public int[] twoSum(int[] nums, int target) {
        int initialCapacity = (int) (nums.length / 0.75f) + 1;
        Map<Integer, Integer> numMap = new HashMap<>(initialCapacity);

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            Integer complementIndex = numMap.get(complement);
            if (complementIndex != null) {
                return new int[]{complementIndex, i};
            }
            numMap.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
}
