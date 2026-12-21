class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord)){
            return 0;
        }
        int transformations = 1;
        Queue<String> que = new LinkedList<>();
        Set<String> set = new HashSet<>(wordList);
        que.offer(beginWord);

        while(!que.isEmpty()){
            int size = que.size();
            for(int i = 0; i < size; i++){
                String word = que.poll();
                for(int j = 0; j < word.length(); j++){
                    StringBuilder str = new StringBuilder(word);
                    for(char ch = 'a'; ch <= 'z'; ch++){
                        str.setCharAt(j, ch);
                        if(set.contains(str.toString())){
                            if(endWord.equals(str.toString())){
                                return transformations + 1;
                            }
                            que.offer(str.toString());
                            set.remove(str.toString());
                        }
                    }
                }
            }
                transformations++;
        }

        return 0;
    }
}
