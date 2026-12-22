class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans= new ArrayList<>();
        solve(0,candidates,target,ans ,new ArrayList<Integer>());
        return ans;

    }
    public void solve(int i,int[] candidates,int target,List<List<Integer>> ans,List<Integer> temp){
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(target < 0  || i== candidates.length){
            return;
        }
        temp.add(candidates[i]);
        solve(i,candidates,target-candidates[i],ans,temp);
        temp.remove(temp.size()-1);
        solve(i+1,candidates,target,ans,temp);

    }
}