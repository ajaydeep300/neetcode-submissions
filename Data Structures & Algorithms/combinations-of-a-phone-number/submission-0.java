class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0){
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();
        String[] digitVals = {"", "", "abc","def","ghi","jkl","mno","pqrs", "tuv","wxyz"};
        backtrack(result, new StringBuilder(), digitVals, digits, 0);

        return result;
    }

    public void backtrack(List<String> result, StringBuilder sb, String[] digitVals, String digits, int index){
        if(sb.length() == digits.length()){
            result.add(new String(sb.toString()));
            return;
        }

        String s = String.valueOf(digits.charAt(index));
        int arrInd = Integer.parseInt(s);
        String digitVal = digitVals[arrInd];
        for(char c : digitVal.toCharArray()){
            sb.append(c);
            backtrack(result, sb, digitVals,digits, index + 1);
            sb.deleteCharAt(sb.length()  - 1);
        }
    }
}
