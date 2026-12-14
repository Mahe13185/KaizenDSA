package NeetCode150.arraysAndHashing;

import java.util.*;

public class TopKFrequentElements {
    public static int[] topKFrequent(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num : arr)
            map.put(num,map.getOrDefault(num,0)+1);
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a));

        int[] res = new int[k];
        for (int i=0;i<k;i++){
            res[i] = list.get(i);
        }
        return res;
    }
    public static int[] topKFrequent_bucketSort(int[] arr, int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : arr)
            map.put(ele,map.getOrDefault(ele,0)+1);

        List<Integer>[] buckets = new ArrayList[arr.length + 1];
        for (Map.Entry<Integer,Integer> entry : map.entrySet()){
            int number = entry.getKey();
            int fre = entry.getValue();

            if (buckets[fre] == null){
                buckets[fre] = new ArrayList<>();
            }
            buckets[fre].add(number);
        }

        int[] res = new int[k];
        int index = 0;
        for (int i=buckets.length -1;i>=0 && index < k;i--){
            if (buckets[i] != null){
                for (int num : buckets[i]){
                    res[index++] = num;
                    if (index == k){
                        break;
                    }
                }
            }
        }
        return res;

    }

    static void main() {
        int[] nums = new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2};
        int k = 2;
        System.out.println(Arrays.toString(topKFrequent_bucketSort(nums,k)));
        System.out.println(Arrays.toString(topKFrequent(nums,k)));
    }
}
