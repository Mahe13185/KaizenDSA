class Solution {
    public int[] topKFrequent(int[] nums, int k) {


        HashMap<Integer,Integer> map = new HashMap<>();

        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }

        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a));

        int[] res = new int[k];

        for(int i=0;i<k;i++){
            res[i] = list.get(i);
        }

        return res;

















        // // BucketSort
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int num : nums)
        //     map.put(num,map.getOrDefault(num,0)+1);
        // List<Integer>[] buckets = new ArrayList[nums.length + 1];
        
        // for(Map.Entry<Integer,Integer> entry : map.entrySet()){
        //     int fre = entry.getValue();
        //     int number = entry.getKey();
        //     if(buckets[fre] == null){
        //         buckets[fre] = new ArrayList<>();
        //     }
        //     buckets[fre].add(number);
        // }

        // int[] res = new int[k];
        // int index = 0;
        // for(int i=buckets.length - 1  ;i>=0;i--){
        //     if(buckets[i] != null){
        //         for(int num : buckets[i]){
        //             res[index++] = num;
        //         }
        //         if(index == k)
        //             break;
        //     }
        // }
        // return res;

        // ************************************************************
        // HashMap loo ki convert chasi frequency ni count cheyali
        // oka list loo ki Key values anni pass cheyali
        // list.sort function tho compatator use chesukoni map.get(b) - map.get(a) tho sort chesi 
        // res array loo ki pass cheyali 

        // 
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int ele : nums)
        //     map.put(ele,map.getOrDefault(ele,0) + 1);
        // List<Integer> list = new ArrayList<>(map.keySet());
        // list.sort( (a,b) -> map.get(b) - map.get(a));

        // int[] res = new int[k];
        // for(int i=0;i<k;i++)
        //     res[i] = list.get(i);
        // return res;
        // ************************************************************

    }
}