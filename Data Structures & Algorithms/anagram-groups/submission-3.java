class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String str = new String(charArray);
            List<String> list = map.getOrDefault(str, new ArrayList<>());
            list.add(s);
            map.put(str, list);
        }

        return new ArrayList<>(map.values());
    }
}

