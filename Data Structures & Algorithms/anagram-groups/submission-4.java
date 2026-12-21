class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String str = new String(arr);
            List<String> list = map.getOrDefault(str , new ArrayList<>());
            list.add(s);
            map.put(str, list);      
        }
        return new ArrayList<>(map.values());
    }
}
