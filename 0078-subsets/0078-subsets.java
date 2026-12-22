class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(0,nums,result,new ArrayList<>());
        return result;
    }
    public void solve (int i,int[] nums,List<List<Integer>> result,List<Integer> temp){
        if( i == nums.length){
            result.add(new ArrayList<>(temp));
            return ;
        }
        temp.add(nums[i]);
        solve(i+1,nums,result,temp);
        temp.remove(temp.size()-1);
        solve(i+1,nums,result,temp);

    }
}