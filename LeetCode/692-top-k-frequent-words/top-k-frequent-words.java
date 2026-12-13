class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String str : words){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        List<String> list = new ArrayList<>(map.keySet());
        list.sort( (a,b) -> {
            if(map.get(a).equals(map.get(b))){
                return a.compareTo(b);
            }
            return map.get(b) - map.get(a);
            });

        List<String> res = new ArrayList<>();
        for(int i=0;i<k;i++){
            res.add(list.get(i));
        }

        return res;
    }
}