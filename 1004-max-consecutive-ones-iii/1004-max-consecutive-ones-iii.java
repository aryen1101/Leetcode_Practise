class Solution {
    public int longestOnes(int[] nums, int k) {


        int left = 0;
        int right = 0;
        int n = nums.length;
        int count0 = 0;
        int max = 0;

        while(right < n){

            if(nums[right] == 0){
                count0++;
            }

            while(count0 > k){

                if(nums[left] == 0){
                    count0--;
                }

                left++;
            }

            max = Math.max(right - left + 1 , max);

            right++;


        }

        return max;

        
    }
}