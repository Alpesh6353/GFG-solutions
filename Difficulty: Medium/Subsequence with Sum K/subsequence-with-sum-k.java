class Solution {
    public boolean check(int[] arr,int k,int i){
        if(k==0) return true;
        else if( k<0 || i==arr.length) return false;
        return (check(arr,k,i+1) || check(arr,k-arr[i],i+1));
    }
    public boolean checkSubsequenceSum(int[] arr, int k) {
        // code here
        return check(arr,k,0);
    }
}