class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int prefix[] = new int[arr.length + 1];
        for(int i=0; i<arr.length; i++){
            prefix[i+1] = prefix[i] + arr[i];
        }
        int sum = 0;
        for(int i=1; i<=arr.length; i+=2){
            for(int start=0; start+i <= arr.length; start++){
                int end = start + i;
                sum += prefix[end] - prefix[start];
            }
        }
        return sum;
    }
}