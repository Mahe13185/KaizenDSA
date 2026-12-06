package Striver.Hashing;

import java.util.HashSet;

public class LongestConsecutiveSequence {
    static  int solution(int[] arr){
        int longest = 1;
        HashSet<Integer> seen = new HashSet<>();
        for (int ele : arr)
            seen.add(ele);
        for (int x : seen){
            int count= 1;
            if(!seen.contains(x-1)) {
                while (seen.contains(x + 1)) {
                    x++;
                    count++;
                }
            }
            if (count > longest)
                longest = count;
        }
        return longest;
    }
    static void main() {
        System.out.println("testing");
        int[] arr = {100,4,200,1,3,2};
        System.out.println(solution(arr));
    }
}
