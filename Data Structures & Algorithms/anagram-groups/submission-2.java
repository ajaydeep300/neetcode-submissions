class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0){
            return new ArrayList<>();
        }

        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> ret = new ArrayList<>();
        for(String str : strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String s = new String(arr);
            if(!map.containsKey(s)){
                map.put(s, new ArrayList());
            }
            map.get(s).add(str);
        }

        for(Map.Entry<String, List<String>> entry : map.entrySet()){
            ret.add(entry.getValue());
        }

        return ret;
    }
}

 
