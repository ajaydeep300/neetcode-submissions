class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            char[] charArr = str.toCharArray();
            Arrays.sort(charArr);
            String s = new String(charArr);
            map.put(s, map.getOrDefault(s, new ArrayList<>()));
            map.get(s).add(str);
        }

        List<List<String>> ret = new ArrayList<>(map.values());

        return ret;
    }
}
