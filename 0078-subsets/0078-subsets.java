class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();
        List<Integer> row = new ArrayList<>();
        generate_subset(0, list, row, nums);
        return list;

    }

    public void generate_subset(int index, List<List<Integer>> list, List<Integer> row, int[] nums) {

        if (index == nums.length) {
            list.add(new ArrayList<>(row));
            return;
        }

        row.add(nums[index]);
        generate_subset(index + 1, list, row, nums);
        row.remove(row.size() - 1);
        generate_subset(index + 1, list, row, nums);

    }
}