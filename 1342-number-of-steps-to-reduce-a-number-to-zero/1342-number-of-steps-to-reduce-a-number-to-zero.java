class Solution {
    public int numberOfSteps(int num) {
        return solve(0,num);
    }
    public int solve(int n,int num){
        if(num == 0){
            return n;
        }
        if(num %2 == 0){
            return solve(n+1,num/2);
        }else{
            return solve(n+1,num-1);
        }
    }
}