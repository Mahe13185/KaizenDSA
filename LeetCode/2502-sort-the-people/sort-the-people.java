class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer,String> map = new HashMap<>();
        
        int n = names.length;
        for(int i=0;i<n;i++){
            map.put(heights[i],names[i]);
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort( (a,b) -> Integer.compare(b,a));

        String[] res = new String[n];


        for(int i =0;i<n;i++){
            res[i] = map.get(list.get(i));
        }
        return res;
    }
}