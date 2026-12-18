class Solution {
    public int totalElements(int[] nums) {
        // code here
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = -1;
        int i=0;
        int j=0;
        while(j<n){
            if(map.isEmpty()) {
                map.put(nums[j],1);
                j++;
            }
            else if(map.containsKey(nums[j]) && map.size()<=2){
                int temp = map.get(nums[j]);
                map.put(nums[j],++temp);
                j++;
            }
            else if(map.size()<2){
                map.put(nums[j],1);
                j++;
            }
            else{
                int le = j-i;
                ans = Math.max(ans,le);
                while(map.size()>=2){
                    int temp = map.get(nums[i]);
                    map.put(nums[i],--temp);
                    if(temp==0) map.remove(nums[i]);
                    i++;
                }
            }
        }
        int le = j-i;
        ans = Math.max(ans,le);
        return ans;
    }
}