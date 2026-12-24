class Solution {
    public boolean bfs(int[][] graph, int[] color, int start){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        color[start] = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int neighbor : graph[curr]){
                if(color[neighbor] == -1){
                    // set alternative color to neighbor
                    // if curr = 0 then 1 - 0 = 1(neighbor color)
                    //if curr = 1 then 1- 1 = 0(neighbor color)
                    color[neighbor] = 1 - color[curr];
                    q.offer(neighbor);
                }else if(color[neighbor] == color[curr]){
                    return false;
                }
            }
        }
        return true;
    }
    //adjacent node have diff colors(as they in diff sets) 
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        //color array used to store color of node 
        //array initialize with -1 as unvisited node
        //0 = set A
        //1 = set B
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for(int i=0; i<n; i++){
            if(color[i] == -1){
                if(!bfs(graph, color, i)){
                    return false;
                }
            }
        }
        return true;
    }
}