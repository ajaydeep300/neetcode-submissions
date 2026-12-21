class Solution {
    StringBuilder sb = new StringBuilder();
    public String encode(List<String> strs) {
        for(String str : strs){
            int len = str.length();
            String lenAdd = Integer.toString(len);
            sb.append(lenAdd).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedStr = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = i;
            while(str.charAt(j) != '#'){
                j++;
            }
            int len = Integer.parseInt(str.substring(i,j));
            i = j + 1;
            j = i + len;
            decodedStr.add(str.substring(i,j));
            i = j;
        }

        return decodedStr;
    }
}
