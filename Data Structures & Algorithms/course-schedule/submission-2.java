class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0; i < numCourses; i++){
            map.put(i, new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            map.get(pre[0]).add(pre[1]);
        }

        Set<Integer> visited = new HashSet<>();
        for(int i = 0; i < numCourses; i++){
            if(!dfs(map,i,visited)){
                return false;
            }
        }
        return true;

    }

    public boolean dfs(Map<Integer, List<Integer>> map, int course, Set<Integer> visit){
        if(visit.contains(course)){
            return false;
        }
        if(map.get(course).size() == 0){
            return true;
        }
        visit.add(course);

        for(int c : map.get(course)){
            if(!dfs(map,c,visit)){
                return false;
            }
        }

        visit.remove(course);

        map.put(course, new ArrayList<>());
        return true;
    }
}
