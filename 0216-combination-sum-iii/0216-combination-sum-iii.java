class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        int[] arr = {1,2,3,4,5,6,7,8,9};
        solve(0,k,n,arr,result,new ArrayList<>());
        return result;
    }
    public void solve(int i,int k,int n,int[] arr, List<List<Integer>> result,List<Integer> temp){
        if(n == 0  && temp.size()==k){
            result.add(new ArrayList<>(temp));
            return;
        }
        if (i == arr.length || n < 0 || temp.size() > k) {
        return;
        }

        temp.add(arr[i]);
        solve(i+1,k,n-arr[i],arr,result,temp);
        temp.remove(temp.size()-1);
        solve(i+1,k,n,arr,result,temp);
    }
}