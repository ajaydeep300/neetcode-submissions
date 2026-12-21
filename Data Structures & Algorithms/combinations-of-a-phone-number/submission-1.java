class Solution {
    String[] digitVals = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs","tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0){
            return new ArrayList<>();
        }

        List<String> ret = new ArrayList<>();
        backtrack(ret, new StringBuilder(), digits, 0);

        return ret;
    }

    public void backtrack(List<String> ret, StringBuilder sb, String digits, int index){
        if(sb.length() == digits.length()){
            ret.add(new String(sb.toString()));
            return;
        }

        String s = String.valueOf(digits.charAt(index));
        int arrInd = Integer.parseInt(s);
        String digitVal = digitVals[arrInd];

        for(char c : digitVal.toCharArray()){
            sb.append(c);
            backtrack(ret, sb, digits, index + 1);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
