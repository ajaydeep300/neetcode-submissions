class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groups = new ArrayList<>();
        Map<String, List<String>> hashlist = new HashMap<>();
        for( String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            if(hashlist.containsKey(key)){
                List<String> val = hashlist.get(key);
                val.add(s);
                hashlist.put(key, val);
                continue;
            }
            List<String> val = new ArrayList<>();
            val.add(s);
            hashlist.put(key, val);

        }

        return new ArrayList<>(hashlist.values());
    }
}

