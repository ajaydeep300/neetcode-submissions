class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> hash = new HashMap<>();
        for(String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            if(hash.containsKey(key)){
                List<String> val = hash.get(key);
                val.add(s);
                hash.put(key,val);
            }else{
                List<String> addnew = new ArrayList<>();
                addnew.add(s);
                hash.put(key,addnew);
            }
        }
        return new ArrayList<>(hash.values());
    }
}
