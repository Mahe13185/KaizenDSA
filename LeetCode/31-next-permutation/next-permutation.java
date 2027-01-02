class Solution {
    public void rotate(int[] arr , int left , int right){
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    public void nextPermutation(int[] arr) {
        int breakPoint = -1;
        int n = arr.length;
        for(int i=n-2;i>=0;i--){
            if(arr[i] < arr[i+1]){
                breakPoint = i;
                break;
            }
        }
        if(breakPoint != -1){
            for(int j=n-1;j>=0;j--){
                if(arr[j] > arr[breakPoint]){
                    int temp = arr[j];
                    arr[j] = arr[breakPoint];
                    arr[breakPoint] = temp;
                    break;
                }
            }
            rotate(arr,breakPoint + 1, n-1);
        }else{
            rotate(arr,0,n-1);
        }
    }
}