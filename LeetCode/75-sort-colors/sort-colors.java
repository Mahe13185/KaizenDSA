class Solution {
    public void sortColors(int[] arr) {
        int low = 0;
        int n = arr.length;
        int high = n - 1;

        int curr = 0;

        for(int i=0;i<n;i++){
            if(arr[curr] == 0){
                int temp = arr[low];
                arr[low] = arr[curr];
                arr[curr] = temp;
                curr++;
                low++;
            }
            else if(arr[curr] == 2){
                int temp = arr[curr];
                arr[curr] = arr[high];
                arr[high] = temp;
                high--;
            }
            else{
                curr++;
            }
        }
        
        
        
        
        // int counter1=0,counter2=0,counter0=0;
        // for(int ele : arr){
        //     if(ele == 0) counter0++;
        //     else if(ele == 1) counter1++;
        //     else counter2++;
        // }
        // for(int i=0;i<counter0;i++){
        //     arr[i] = 0;
        // }
        // for(int i=counter0;i<counter0+counter1;i++){
        //     arr[i] = 1;
        // }
        // for(int i=counter0+counter1;i<arr.length;i++){
        //     arr[i] = 2;
        // }
    }
}