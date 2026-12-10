class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        int n = bloomDay.length;

        if ((long)m * k > n) return -1;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        int ans = -1;

        for(int i = 0; i < n; i++){
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }

        while(low <= high){

            int mid = low + (high - low) / 2;

            if(check(bloomDay, m, k, mid)){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }

        return ans;
    }

    public boolean check(int[] bloomDay, int m, int k, int day){

        int bouquet = 0;
        int flower = 0;

        for(int i = 0; i < bloomDay.length; i++){

            if(bloomDay[i] <= day){
                flower++;
            }
            else{
                flower = 0;
            }

            if(flower == k){
                bouquet++;
                flower = 0;
            }
        }

        return bouquet >= m;
    }
}