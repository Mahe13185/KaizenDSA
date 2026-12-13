class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();

        for(String str : words){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        List<String>[] buckets = new ArrayList[words.length + 1];

        for(Map.Entry<String,Integer> entry : map.entrySet()){
            int fre = entry.getValue();
            String word = entry.getKey();

            if(buckets[fre] == null){
                buckets[fre] = new ArrayList<>();
            }
            buckets[fre].add(word);
        }
        for(int i=1;i<=words.length;i++){
            if(buckets[i] != null){
                Collections.sort(buckets[i]);
            }
        }
        List<String> res = new ArrayList<>();
        for(int i=words.length;i>=1;i--){
            if(buckets[i] != null){
            for(String str : buckets[i]){
                res.add(str);
            
            if(res.size()==k)
                return res;
            }
        }
        }

        return res;
        // HashMap<String,Integer> map = new HashMap<>();
        // for(String str : words){
        //     map.put(str,map.getOrDefault(str,0)+1);
        // }
        // List<String> list = new ArrayList<>(map.keySet());
        // list.sort( (a,b) -> {
        //     if(map.get(a).equals(map.get(b))){
        //         return a.compareTo(b);
        //     }
        //     return map.get(b) - map.get(a);
        //     });

        // List<String> res = new ArrayList<>();
        // for(int i=0;i<k;i++){
        //     res.add(list.get(i));
        // }
        
        // return res;
    }
}