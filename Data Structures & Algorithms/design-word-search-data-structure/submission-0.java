class WordDictionary {
    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for(char c : word.toCharArray()){
            int idx = c - 'a';
            if(curr.children[idx]==null){
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;
        return dfs(0,word,curr);
    }

    public boolean dfs(int idx, String word, TrieNode root){
        TrieNode curr = root;

        for(int i = idx;i<word.length();i++){
            char c = word.charAt(i);
            if(c=='.'){
                for(TrieNode child : curr.children){
                    if(child!=null && dfs(i+1,word,child)){
                        return true;
                    }
                }
                return false;
            }else{
                if(curr.children[c-'a']==null){
                    return false;
                }
                curr = curr.children[c-'a'];
            }

        }
        return curr.isEndOfWord;
    }
}

class TrieNode{
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord = false;
}
