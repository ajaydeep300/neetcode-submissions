class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String str : tokens){
            if(str.length() == 1){
                if(str.equals("+")){
                    stack.push(stack.pop() + stack.pop());
                }
                else if(str.equals("-")){
                    int one = stack.pop();
                    int two = stack.pop();
                    stack.push(two - one);
                }
                else if(str.equals("/")){
                    int one = stack.pop();
                    int two = stack.pop();
                    stack.push(two / one);
                }
                else if(str.equals("*")){
                    stack.push(stack.pop() * stack.pop());                   
                }else{
                 stack.push(Integer.parseInt(str));
                }
            }
            else{
                stack.push(Integer.parseInt(str));
            }
        }
        return stack.pop();
    }
}
