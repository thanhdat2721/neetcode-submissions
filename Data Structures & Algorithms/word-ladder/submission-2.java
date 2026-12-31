class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if(!words.contains(endWord)){
            return 0;
        }
         Queue<String>q = new LinkedList<>();
         q.offer(beginWord);
         int res = 0;
         while(!q.isEmpty()){
            res++;
            int size = q.size();
            for(int i=0;i<size;i++){
                String word = q.poll();
                if(word.equals(endWord)){
                    return res;
                }
                for(int j=0;j<word.length();j++){
                    for(char c = 'a';c<='z';c++){
                        if(word.charAt(j)==c){
                            continue;
                        }
                        String neigh = word.substring(0,j)+c+word.substring(j+1);

                        if(!words.contains(neigh)){
                            continue;
                        }
                        q.offer(neigh);
                        words.remove(neigh);
                    }
                }
            }
         }
         return 0;
    }
    public int ladderLength1(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if(!words.contains(endWord)){
            return 0;
        }

        Map<String, Integer> beginStep = new HashMap<>();
        Map<String, Integer> endStep = new HashMap<>();
        Queue<String>beginQ = new LinkedList<>();
        Queue<String>endQ = new LinkedList<>();
        beginQ.offer(beginWord);
        endQ.offer(endWord);
        beginStep.put(beginWord,1);
        endStep.put(endWord,1);

        while(!beginQ.isEmpty() && !endQ.isEmpty()){
            if(beginQ.size()>endQ.size()){
                Queue<String> temp = beginQ;
                beginQ = endQ;
                endQ = temp;
                Map<String, Integer> mapT = beginStep;
                beginStep = endStep;
                endStep = mapT;
            }
            int size = beginQ.size();
            for(int i=0;i<size;i++){
                String curr = beginQ.poll();
                int step = beginStep.get(curr);
                for(int j=0;j<curr.length();j++){
                    for(char c='a';c<='z';c++){
                        if(curr.charAt(j)==c){
                            continue;
                        }
                        String neigh = curr.substring(0,j) + c + curr.substring(j+1);
                        if(!words.contains(neigh)){
                            continue;
                        }
                        if(endStep.containsKey(neigh)){
                            return step + endStep.get(neigh);
                        }
                        if(!beginStep.containsKey(neigh)){
                            beginStep.put(neigh,step+1);
                            beginQ.offer(neigh);
                        }
                    }
                }
            }
        }
        return 0;
    }
}
