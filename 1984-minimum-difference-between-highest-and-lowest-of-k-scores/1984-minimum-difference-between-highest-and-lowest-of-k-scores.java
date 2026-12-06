class Solution {
    public int minimumDifference(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);
        int i = 0;
        int j = 0;
        int mini = Integer.MAX_VALUE;
        while(j<n){
            if(j-i+1 < k){
                j++;
            }
            else if(j-i+1 == k){
                mini = Math.min(mini, arr[j] - arr[i]);
                i++;
                j++;
            }
        }
        return mini;
    }
} 