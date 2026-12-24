class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,candidates,target,result,new ArrayList<>());
        return result;
    }
    public void solve(int i,int[] candidates,int target,List<List<Integer>> result, List<Integer> temp){
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(i == candidates.length || candidates[i]>target){
            return ;
        }
        temp.add(candidates[i]);
        solve(i+1,candidates,target-candidates[i],result,temp);
        temp.remove(temp.size()-1);
        while(i+1<candidates.length && candidates[i]== candidates[i+1]){
            i++;
        }
        solve(i+1,candidates,target,result,temp);
    }
}