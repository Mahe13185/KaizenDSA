class Solution {
    public int longestConsecutive(int[] nums) {
        
        
        

        // O(n2);
        int n = nums.length;
        if (n==0) return 0;
        int largest = 1;
        HashSet<Integer> seen = new HashSet<>();
        for(int ele : nums)
            seen.add(ele);
        
        for(int x : seen){
            if(!seen.contains(x-1)){
                int count = 1;
                while(seen.contains(x+1)){
                        x++;
                        count++;
                }
                if(count > largest)
                    largest = count;
            }
        }
        return largest;
    }
}