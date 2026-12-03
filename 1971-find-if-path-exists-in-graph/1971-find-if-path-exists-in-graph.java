class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
     List<List<Integer>> ls = new ArrayList<>();
        for(int i=0;i<n;i++){
            ls.add(new ArrayList<>());
        }
        for(int edge[]:edges){
            int s = edge[0];
            int d = edge[1];
            ls.get(s).add(d);
            ls.get(d).add(s);
        }
        boolean visited[] = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(source);
        visited[source] = true;
        while(!queue.isEmpty()){
            int current = queue.poll();
            if(current == destination){
                return true;
            }
            for(int neighbours:ls.get(current)){
                if(!visited[neighbours]){
                    queue.add(neighbours);
                    visited[neighbours] = true;
                }
            }
        }
        return false;
    }
}