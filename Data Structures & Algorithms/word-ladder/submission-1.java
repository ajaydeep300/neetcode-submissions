class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord)){
            return 0;
        }
        Set<String> wordSet = new HashSet<>();
        for(String word : wordList){
            wordSet.add(word);
        }

        Queue<String> que = new LinkedList<>();
        que.add(beginWord);

        int result = 1;
        while(!que.isEmpty()){
            int size = que.size();
            for(int i = 0; i < size; i++){
                String word = que.poll();
                for(int j = 0; j < word.length(); j++){
                    StringBuilder sb = new StringBuilder(word);
                    for(char ch = 'a'; ch <= 'z'; ch++){
                        sb.setCharAt(j, ch);
                        if(wordSet.contains(sb.toString())){
                            String match = sb.toString();
                            if(match.equals(endWord)){
                                return result + 1;
                            }
                            que.offer(match);
                            wordSet.remove(match);
                        }
                    }
                }
            }
            result++;
        }

        return 0;
    }
}
