// ==========================================================
// 802. Find Eventual Safe States
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 4 ms (Beats 100%)
// Memory     : 65 MB (Beats 9%)
// Link       : https://leetcode.com/problems/find-eventual-safe-states/
// ==========================================================

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int [] vis = new int [n];
        int [] pathvis = new int [n];
        int [] check = new int [n];

        for(int i=0;i<n;i++){
            if(vis[i]==0){
                dfs(i , graph , vis , pathvis , check);
            }
        }
        List<Integer> safenodes = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(check[i] == 1){
                safenodes.add(i);
            }
        }
        return safenodes;
    }
    boolean dfs(int node ,int[][] graph , int [] vis , int [] pathvis , int [] check ){
        vis[node] = 1;
        pathvis[node] = 1;
        check[node] = 0;

       //---traverse for adjacent nodes---
        for(int i:graph[node]){
            //---when the nodes is not visited---            
            if(vis[i]==0){
                if(dfs(i , graph , vis, pathvis , check)==true){
                    return true;
                }
            //--if the nodes has been previously visited--
            //--but it has to visited on the same path--
            }else if(pathvis[i]==1){
                return true;
            }
        }
        check[node] = 1;
        pathvis[node] = 0;
        return false;
    }
}