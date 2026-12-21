class Solution {
    public boolean isValid(String s) {
        if(s.length() % 2 != 0){
            return false;
        }
        Map<Character, Character> valid = new HashMap<>();
        valid.put('}', '{');
        valid.put(')','(');
        valid.put(']', '[');
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(!valid.containsKey(c)){
                stack.push(c);
            }
            else{
                if(!stack.isEmpty() && stack.peek() == valid.get(c)){
                    stack.pop();
                }else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
