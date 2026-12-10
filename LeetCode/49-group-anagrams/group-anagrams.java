class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        
        for(String word : strs){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String str = new String(chars);
            map.putIfAbsent(str,new ArrayList<>());
            map.get(str).add(word);
        }
        return new ArrayList<>(map.values());
    }
}