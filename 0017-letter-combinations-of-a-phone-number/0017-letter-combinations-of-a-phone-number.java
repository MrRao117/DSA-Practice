class Solution {
    
    public static void solve(String digits, int index, String[] mapping, List<String> result, StringBuilder output){
        //base case
        // we have processed whole string and index is out of string now
        if(index==digits.length()){
            result.add(output.toString());
            return;
        }

        //one case i will solve
        // one block i have to fill and other will be taken care by recursion
        int value = digits.charAt(index)-'0';
        String mappedString = mapping[value];
        for(int i=0; i<mappedString.length(); i++){
            output.append(mappedString.charAt(i));
            solve(digits, index+1, mapping, result, output);
            //undo step of backtracing
            output.deleteCharAt(output.length()-1);
        }

    }
    
    public List<String> letterCombinations(String digits) {
        String[] mapping = {"","","abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        List<String> result = new ArrayList<>();
        int index = 0;
        StringBuilder output = new StringBuilder();;
        solve(digits, index, mapping, result, output);
        return result;
    }
}