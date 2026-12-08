
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long[] prefix = new long[n];
        long[] suffix = new long[n];

        long sum = 0;

        for(int i = 0; i < n; i++){
            sum += nums[i];
            prefix[i] = sum / (i + 1);
        }

        sum = 0;

        for(int i = n - 1; i >= 0; i--){
            sum += nums[i];
            suffix[i] = sum / (n - i);
        }

        long min = Long.MAX_VALUE;
        int minIndex = 0;

        for(int i = 0; i < n; i++){

            long leftAvg = prefix[i];

            long rightAvg = 0;

            if(i != n - 1){
                rightAvg = suffix[i + 1];
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < min){
                min = diff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
