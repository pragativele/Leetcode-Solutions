class Solution {
    public boolean dfs(List<List<Integer>> adj, int start, int[] vis){
        //idea behind this 0,1,2 marking as 
        //mark every node as 1 when it encounter for 1st time
        //find there neighbor and mark them as 1 
        //when last node mark as 1 and there is no next next then that last node mark as 2
        //and return back to its parent node like that all nodes are mark 2
        //but it cycle is present that (1)mark node find again as another node neighbor and cycle is detected
        if(vis[start] == 1){ //cycle detcetion
            return false;
        }
        if(vis[start] == 2){ 
            return true;
        }
        vis[start] = 1;
        for(int neighbor : adj.get(start)){
            if(!dfs(adj,neighbor, vis)){
                return false;
            }
        }
        vis[start] = 2;
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int p[] : prerequisites){
            adj.get(p[1]).add(p[0]);
        }
        int[] vis = new int[numCourses];
        for(int i=0; i<numCourses; i++){
            if(vis[i] == 0){
                if(!dfs(adj, i, vis)){
                    return false;
                }
            }
        }
        return true;
    }
}