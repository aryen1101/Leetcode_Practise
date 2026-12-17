class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {

        return solve(nums, goal) - solve(nums, goal-1);
        
    }


    public int solve(int[] nums, int k){

        if(k < 0) return 0;

        int left = 0;
        int sum = 0;
        int count = 0;
        int n = nums.length;
        int right = 0;

        while(right < n){

            sum += nums[right];

            while(sum > k){

                sum -= nums[left];
                left++;
            }

            count += right - left + 1;
            right++;
        }

        return count;
    }
}