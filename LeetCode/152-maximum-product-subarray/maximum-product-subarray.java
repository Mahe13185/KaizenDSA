class Solution {
    public int maxProduct(int[] arr) {
        int prefix = 1;
        int n = arr.length;
        int suffix = 1;
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            prefix *= arr[i];
            suffix  *= arr[n - 1 - i];

            ans = Math.max(ans,Math.max(prefix,suffix));

            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;
        }
        return ans;
    }
}