class Solution {
    public boolean bfs(List<List<Integer>> adj, int[] color, int start){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        color[start] = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int neighbor : adj.get(curr)){
                if(color[neighbor] == -1){
                    color[neighbor] = 1 - color[curr];
                    q.offer(neighbor);
                }else if(color[neighbor] == color[curr]){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<= n; i++){
            adj.add(new ArrayList<>());
        }
        for(int edge[] : dislikes){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        int color[] = new int[n+1];
        Arrays.fill(color, -1);
        for(int i=1; i<=n; i++){
            if(color[i] == -1){
                if(!bfs(adj, color, i)){
                    return false;
                }
            }
        }
        return true;
    }
}