class Solution {
    public int search(int[] nums, int target) {

        int minIndex = findMin(nums);

        if(minIndex == 0){
            return binarySearch(nums, 0 , nums.length - 1, target);
        }

        else if(target >= nums[0] && target <= nums[minIndex-1]){
            return binarySearch(nums, 0 , minIndex - 1 , target);
        }

        else{
            return binarySearch(nums, minIndex, nums.length - 1 , target);
        }
        

    }

    public int findMin(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        while(start < end){

            int mid = (end + start)/2;

            if(nums[mid] > nums[end]){
                start = mid + 1;
            }
            else{
                end = mid;
            }

            
        }

        return start;
        
    }


    public int binarySearch(int[] nums, int start, int end, int target){
        while(start <= end){
            int mid = start + (end - start)/2;

            if(nums[mid] == target) return mid;
            else if(nums[mid] > target){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return -1;

    
    }
}