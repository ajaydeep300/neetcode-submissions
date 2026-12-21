class Solution {
    public boolean isValid(String s) {
        if(s.length() % 2 != 0){
            return false;
        }
        Map<Character, Character> combMap = new HashMap<>();
        Stack<Character> stack = new Stack<>();
        combMap.put('}', '{');
        combMap.put(']', '[');
        combMap.put(')', '(');

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(combMap.containsKey(c)){
                if(!stack.isEmpty() && stack.peek() == combMap.get(c)){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
            else{
                stack.push(c);
            }
        }

        return stack.isEmpty();
    }
}
