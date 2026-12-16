class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        int n = arr.length;
        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<k-1;i++){
            if(arr[i]<0) q.add(i);
        }
        for(int i=k-1;i<n;i++){
            if(arr[i] < 0) q.add(i);
            
            if(q.size() > 0 && i-q.peek() >= k) q.poll();
            if(q.isEmpty()) ans.add(0);
            else ans.add(arr[q.peek()]);
        }
        return ans;
    }
}