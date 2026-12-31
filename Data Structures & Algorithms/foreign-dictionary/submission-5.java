class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adjs = new HashMap<>();
        Map<Character,Integer>indegree = new HashMap<>();

        for(String word : words){
            for(char c : word.toCharArray()){
                adjs.putIfAbsent(c,new HashSet<>());
                indegree.put(c,0);
            }
        }

        for(int i=0;i<words.length-1;i++){
            String firstWord = words[i];
            String secondWord = words[i+1];
            int minLength = Math.min(firstWord.length(),secondWord.length());
            if(firstWord.length()>secondWord.length() &&
            firstWord.substring(0,minLength).equals(secondWord.substring(0,minLength))){
                return "";
            }

            for(int j=0;j<minLength;j++){
                if(firstWord.charAt(j)!=secondWord.charAt(j)){
                    if(!adjs.get(firstWord.charAt(j)).contains(secondWord.charAt(j))){
                        adjs.get(firstWord.charAt(j)).add(secondWord.charAt(j));
                        indegree.put(secondWord.charAt(j),indegree.get(secondWord.charAt(j))+1);
                    }
                    break;
                }
            }
        }

        Queue<Character> q = new LinkedList<>();

        for(char c : indegree.keySet()){
            if(indegree.get(c)==0){
                q.offer(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!q.isEmpty()){
            char c = q.poll();
            sb.append(c);
            for(char neigh : adjs.get(c)){
                indegree.put(neigh, indegree.get(neigh)-1);
                if(indegree.get(neigh)==0){
                    q.offer(neigh);
                }
            }
        }
        if(sb.length()!=indegree.size())return "";
        return sb.toString();
    }
}
