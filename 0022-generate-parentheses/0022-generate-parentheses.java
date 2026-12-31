class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        solve(n,0,0,"",result);
        return result;
    }
    public void solve(int n,int start,int end,String temp,List<String> result){
        if(temp.length()== 2*n){
            result.add(temp);
            return;
        }
        if(start<n){
            solve(n,start+1,end,temp+"(",result);
        }
        if(start>end){
            solve(n,start,end+1,temp+")",result);
        }
    }
}