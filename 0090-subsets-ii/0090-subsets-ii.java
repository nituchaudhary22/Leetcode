class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        solve(0,nums,result,new ArrayList<>());
        return result;
    }
    public void solve(int i,int[] nums,List<List<Integer>> result,List<Integer> temp){
        if(i == nums.length){
            if(!result.contains(temp)){
            result.add(new ArrayList<>(temp));
            }
            return;
        }
        temp.add(nums[i]);
        solve(i+1,nums,result,temp);
        temp.remove(temp.size()-1);
        solve(i+1,nums,result,temp);
    }
}