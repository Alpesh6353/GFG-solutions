class Solution {
    public int findMaxAverage(List<Integer> nums, int k) {
        // code here
        int n = nums.size();
        double sum = 0;
                int j = -1;
                for(int i=0;i<k;i++){
                    sum += nums.get(i);
                    j = i;
                }
                double fans = sum/k;
                int i = 0;
                j = j+1;
                int p = 0;
                while(j<n){
                    double temp = sum + nums.get(j) - nums.get(i);
                    double avg = temp/k;
                    if(avg >= fans){
                        fans = avg;
                        sum = temp;
                        i++;
                        p = i;
                        j++;
                    }  
                    else {
                        sum = temp;
                        i++;
                        j++;
                    }
                }
                return p;
    }
}