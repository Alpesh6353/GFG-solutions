class Solution {
    int countPairs(int arr[], int target) {
        int n = arr.length;
        Arrays.sort(arr);

        int i = 0, j = n-1, count = 0;
        while (i < j) {
            int add = arr[j] + arr[i];

            if (add < target) i++;
            else if (add > target) j--;
            else {
                if (arr[i] == arr[j]) {
                    int len = j-i+1;
                    count += len*(len-1) / 2;
                    break;
                } else {
                    int freq1 = 1, freq2 = 1;


                    while (i < j && arr[i] == arr[i+1]) {
                        i++;
                        freq1++;
                    }
                    while (j > i && arr[j] == arr[j-1]) {
                        j--;
                        freq2++;
                    }

                    i++;
                    j--;

                    count += freq1*freq2;
                } 
            }
        }

        return count;
    }
}