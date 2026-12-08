class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int windowsum = 0;
        for(int i=0; i<k; i++){
            windowsum += arr[i];
        }
        
        int maxsum = windowsum;
        int count = 0;
        if(windowsum >= (k*threshold)) count++;

        for(int i=k; i<arr.length; i++){
            windowsum = windowsum - arr[i-k] + arr[i];
            if(windowsum >= (k*threshold)) count++;
        }
        return count;
    }
}