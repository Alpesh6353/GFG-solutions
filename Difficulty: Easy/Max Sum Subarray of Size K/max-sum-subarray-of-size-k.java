class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int n = arr.length;
        int ans = 0;
        int fans = Integer.MIN_VALUE;
        int l = -1;
        for(int i=0;i<k;i++){
            ans += arr[i];
            l=i;
        }
        fans = ans;
        int j = l+1;
        int i = 0;
        while(j<n){
            int sum = ans + arr[j] - arr[i];
            if(sum >= fans){
                fans = sum;
                ans = sum;
                i++;
                j++;
            }
            else {
                ans = sum;
                i++;
                j++;
            }
        }
        return fans;
    }
}