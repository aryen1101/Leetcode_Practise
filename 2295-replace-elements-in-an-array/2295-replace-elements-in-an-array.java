class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {


        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0 ; i  < n ; i++){
            map.put(nums[i] , i);
        }

        for(int[] operation: operations){
            int old = operation[0];
            int neW = operation[1];

            int index = map.get(old);

            nums[index] = neW;

            map.remove(old);
            map.put(neW, index); 
        }

        return nums;
        
    }
}