class Solution {
    public List<List<Integer>> subsets(int[] nums) {


        List<List<Integer>> list = new ArrayList<>();
        List<Integer> row = new ArrayList<>();

        generate(0, nums, list, row);

        return list;
        
    }

    public void generate(int index, int[] nums, List<List<Integer>> list, List<Integer> row){

        if(index == nums.length){
            list.add(new ArrayList<>(row));
            return;
        }

        row.add(nums[index]);
        generate(index+1, nums, list, row);
        row.remove(row.size() - 1);
        generate(index+1, nums, list, row);
    }
}