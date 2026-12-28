class Solution {
    public void set(String s,String temp,List<String> ans,int i){
        if(i==s.length()){
            ans.add(temp);
            return;
        }
        char ch = s.charAt(i);
        set(s,temp,ans,i+1);
        set(s,temp + ch,ans,i+1);
    }
    public List<String> powerSet(String s) {
        // Code here
        List<String> ans = new ArrayList<>();
        set(s,"",ans,0);
        Collections.sort(ans);
        return ans;
    }
}