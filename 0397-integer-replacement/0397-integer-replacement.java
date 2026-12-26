import java.util.*;

class Solution {

    HashMap<Long, Integer> dp = new HashMap<>();

    public int integerReplacement(int n) {
        return solve((long)n);
    }

    public int solve(long num) {

        // Base case
        if(num == 1) {
            return 0;
        }

        // Check if answer already exists
        if(dp.containsKey(num)) {
            return dp.get(num);
        }

        int ans;

        if(num % 2 == 0) {
            ans = 1 + solve(num / 2);
        } 
        else {
            ans = 1 + Math.min(solve(num + 1), solve(num - 1));
        }

        // Store the answer
        dp.put(num, ans);

        return ans;
    }
}