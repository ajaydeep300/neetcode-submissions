class Solution {

    public String encode(List<String> strs) {
        StringBuilder ret = new StringBuilder();
        for(String str : strs){
            int len = str.length();
            String lenstr = Integer.toString(len);
            ret.append(lenstr).append('#').append(str);
        }
        return ret.toString();
    }

    public List<String> decode(String str) {
        List<String> ret = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = i;
            while(str.charAt(j) != '#'){
                j++;
            }
            int len = Integer.parseInt(str.substring(i,j));
            i = j + 1;
            j = i + len;
            ret.add(str.substring(i, j));
            i = j;
        }

        return ret;
    }
}
