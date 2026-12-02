class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) {
            int secondNumber = target - nums[i];
            if(map.containsKey(secondNumber)) {
                return new int[] {map.get(secondNumber), i};
            }
            map.put(nums[i], i);
        }
        return new int[] {0, 0};
    }
}
