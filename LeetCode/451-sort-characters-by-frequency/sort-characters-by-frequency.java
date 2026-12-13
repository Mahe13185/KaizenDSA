class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        List<Map.Entry<Character,Integer>> list = new ArrayList<>(map.entrySet());
        list.sort( (a,b) -> b.getValue() - a.getValue());
        StringBuilder str = new StringBuilder();
        
        for(Map.Entry<Character,Integer> entry : list){
            char ch = entry.getKey();
            int count = entry.getValue();
            for(int i=0;i<count;i++){
                str.append(ch);
            }
        }
        return str.toString();

        // HashMap<Character,Integer> seen = new HashMap<>();
        // for(int i=0;i<s.length();i++){
        //     seen.put(s.charAt(i) , seen.getOrDefault(s.charAt(i),0) + 1);
        // }
        // List<Map.Entry<Character,Integer>> list = new ArrayList<>(seen.entrySet());

        // list.sort( (a,b) -> b.getValue() - a.getValue());

        // StringBuilder res = new StringBuilder();

        // for(Map.Entry<Character,Integer> entry : list){
        //     char ch = entry.getKey();
        //     int count = entry.getValue();
        //     for(int i=0;i<count;i++){
        //         res.append(ch);
        //     }
        // }
        // return res.toString();
    }
}