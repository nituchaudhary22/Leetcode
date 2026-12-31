class Solution {
    public List<String> letterCombinations(String digits) {
        String[] arr = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> output = new ArrayList<>();
        solve(digits,arr,output,0,new StringBuilder());
        return output;
    }
    public static void solve(String digits,String[] arr, List<String> output,int i,StringBuilder temp){
        if(i>=digits.length()){
            output.add(temp.toString());
            return;
        }
        int digit = digits.charAt(i)-'0';
        String letters = arr[digit];
        for(int j=0;j<letters.length();j++){
            char ch = letters.charAt(j);
            temp.append(ch);
            solve(digits,arr,output,i+1,temp);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}