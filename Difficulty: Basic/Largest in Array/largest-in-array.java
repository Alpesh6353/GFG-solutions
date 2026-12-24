class Solution {
    public static int large(int[] arr,int i,int maxnum){
        if(arr.length == i) return maxnum;
        maxnum = Math.max(arr[i],maxnum);
        return large(arr,i+1,maxnum);
    }
    public static int largest(int[] arr) {
        // code here
        return large(arr,0,Integer.MIN_VALUE);
        
    }
}
