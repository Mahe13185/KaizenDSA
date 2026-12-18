class Solution {
    public int[] sortedSquares(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        int[] newArray = new int[arr.length];
        int index = arr.length - 1;
        while(left <= right){
            int leftSqrt = arr[left] * arr[left];
            int rightSqrt = arr[right] * arr[right];

            if(leftSqrt < rightSqrt){
                newArray[index] = rightSqrt;
                index--;
                right--;
            }else{
                newArray[index] = leftSqrt;
                index--;
                left++;
            }
        }
        return newArray;


















        // int left = 0;
        // int right = arr.length - 1 ;
        // int[] newarr = new int[arr.length];
        // int index = arr.length - 1;

        // while(left <= right){
        //     int leftsqrt = arr[left] * arr[left];
        //     int rightsqrt = arr[right] * arr[right];
            
        //     if(leftsqrt < rightsqrt){
        //         newarr[index] = rightsqrt;
        //         right--;
        //         index--;
        //     }
        //     else{
        //         newarr[index] = leftsqrt;
        //         left++;
        //         index--;
        //     }
        // }
        // return newarr;
    }
}