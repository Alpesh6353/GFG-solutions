class Solution {
    public ArrayList<Integer>  large(int[] arr,int i,int maxnum,int minnum,ArrayList<Integer>  ans){
            if(arr.length == i){
                ans.add(minnum);
                ans.add(maxnum);
                return ans;
            }
            maxnum = Math.max(arr[i],maxnum);
            minnum = Math.min(arr[i],minnum);
            return large(arr,i+1,maxnum,minnum,ans);
        }
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        ArrayList<Integer> ans = new ArrayList<>();
        return large(arr,0,Integer.MIN_VALUE,Integer.MAX_VALUE,ans);
    }
}
