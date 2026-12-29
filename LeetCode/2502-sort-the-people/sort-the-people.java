class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        Map<Integer,String> map = new TreeMap<>( (a,b) -> Integer.compare(b,a));
        int n = names.length;

        for(int i=0;i<n;i++){
            map.put(heights[i],names[i]);
        }
        
        return map.values().toArray(new String[0]);








        // HashMap<Integer,String> map = new HashMap<>();
        // int n = names.length;
        // for(int i=0;i<n;i++){
        //     map.put(heights[i],names[i]);
        // }
        // List<Integer> list = new ArrayList<>(map.keySet());
        // list.sort( (a,b) -> Integer.compare(b,a));

        // String[] res = new String[n];


        // for(int i =0;i<n;i++){
        //     res[i] = map.get(list.get(i));
        // }
        // return res;
    }
}