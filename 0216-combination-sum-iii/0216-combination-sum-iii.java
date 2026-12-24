class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        solve(1,k,n,result,new ArrayList<>());
        return result;
    }
    public void solve(int i,int k,int n, List<List<Integer>> result,List<Integer> temp){
        if(n == 0  && temp.size()==k){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(n< 0 || temp.size() > k || i>9){
            return;
        }        
        temp.add(i);
        solve(i+1,k,n-i,result,temp);
        temp.remove(temp.size()-1);
        solve(i+1,k,n,result,temp);
    }
}