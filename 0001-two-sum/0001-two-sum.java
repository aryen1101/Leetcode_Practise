class Solution {
    public int[] twoSum(int[] nums, int target) {

        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){

            if(map.containsKey(target - nums[i])){
                int index1 = i;
                int index2 = map.get(target - nums[i]);

                return new int[]{index1, index2};
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }
}