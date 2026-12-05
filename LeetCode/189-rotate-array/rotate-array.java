class Solution {
    public static int[] rotateArr(int start, int end, int[] nums){
            while(start < end){
                int temp = nums[start];
                nums[start] = nums[end];
                nums[end] = temp;
                start++;
                end--;
            }
            return nums;
        }
    public void rotate(int[] nums, int k) {
        k= k%nums.length;
        rotateArr(0,nums.length-1,nums);
        rotateArr(0,k-1,nums);
        rotateArr(k,nums.length-1,nums);
    }
}