class Solution {
    public void bfs(int[][] isConnected, boolean[] vis, int start){
        Queue<Integer> q = new LinkedList<>();
        //mark row as visited
        vis[start] = true;
        q.offer(start);
        while(!q.isEmpty()){
            int curr = q.poll();
            //check col for curr if they are connected
            //in matrix if 1-2 are connected then 2-1 are also connected so counting them indivisually occures error 
            //thats why at the time of col visited count is not inc
            for(int j=0; j<isConnected.length; j++){
                if(isConnected[curr][j] == 1 && (!vis[j])){
                    vis[j] = true;
                    q.offer(j);
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = 0;
        boolean vis[] = new boolean[n];
        //check city row by row 
        for(int i=0; i<n; i++){
            //if city is not visited then inc count and call helper fun for checking its connected col
            if(!vis[i]){
                count++;
                bfs(isConnected, vis, i);
            }
        }
        return count;
    }
}