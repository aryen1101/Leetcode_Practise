class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> row = new ArrayList<>();

        generate(0, candidates, target, 0, list, row);

        return list;
        
    }

    public void generate(int index, int[] candidates, int target, int sum, List<List<Integer>> list, List<Integer> row){

        if(sum == target){
            list.add(new ArrayList<>(row));
        }

        if(index == candidates.length || sum > target) return;

        for(int i = index ; i < candidates.length ; i++){

            if(i > index && candidates[i] == candidates[i-1]) continue;

            if(candidates[i] + sum > target) break;

            row.add(candidates[i]);

            generate(i + 1, candidates, target, sum + candidates[i], list, row);

            row.remove(row.size() - 1);
        }
    }
}