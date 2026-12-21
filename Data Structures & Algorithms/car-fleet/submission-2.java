class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] map = new int[position.length][2];
        for(int i = 0; i < position.length; i++){
            map[i][0] = position[i];
            map[i][1] = speed[i];
        }
        Stack<Double> stack = new Stack<>();
        Arrays.sort(map, (a,b) -> b[0] - a[0]);

        for(int[] pair : map){
            stack.push((double) (target - pair[0]) / pair[1]);

            if(stack.size() >= 2 && stack.peek() <= stack.get(stack.size() - 2)){
                stack.pop();
            }
        }

        return stack.size();
    }
}
