class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         Map<String,ArrayList<String>> m = new HashMap<>();

        for(String str : strs){
            int[] count = new int[26];
            for(char c : str.toCharArray()){
                count[c-'a']++;
            }
            String id = Arrays.toString(count);
            m.computeIfAbsent(id,k->new ArrayList<>()).add(str);
        }

        
        return new ArrayList<>(m.values());
    }
}
