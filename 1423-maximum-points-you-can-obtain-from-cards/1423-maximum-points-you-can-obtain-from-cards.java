class Solution {
    public int maxScore(int[] arr, int k) {
        int sum = 0;
        int n = arr.length;
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        int max = sum, i = k-1, j=n-1;
        for( i=k-1;i>=0;i--){
            sum -= arr[i];
            sum += arr[j];
            max = Math.max(max, sum);
            j--;
        }
        return max;
    }
}