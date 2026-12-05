class Solution {
    public void moveZeroes(int[] arr) {
        int i=0,j=0;
        for(int ele : arr){
            if(ele != 0){
                arr[i] = arr[j];
                i++;
                j++;
            }else{
                j++;
            }
        }
        for(int k=i;k<arr.length;k++){
            arr[k] =0;
        }
//         int j = -1;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i] == 0){
//                 j=i;
//                 break;
//             }
//         }
//         if(j == -1) return;
//         for(int i = j+1;i<arr.length;i++){
//             if(arr[i] != 0){
//                 int temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j] = temp;
//                 j++;
//                             }
//         }
}
}