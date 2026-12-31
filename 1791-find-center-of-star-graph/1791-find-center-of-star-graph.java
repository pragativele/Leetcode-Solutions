class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int freq[] = new int[n+2];
        for(int i=0; i<n; i++){
            int a = edges[i][0];
            int b = edges[i][1];
            freq[a]++;
            freq[b]++;
            if(freq[a] == n){
                return a;
            }
            if(freq[b] == n){
                return b;
            }
        }
        return -1;
    }
}