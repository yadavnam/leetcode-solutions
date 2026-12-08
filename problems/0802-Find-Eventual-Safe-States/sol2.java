// ==========================================================
// 802. Find Eventual Safe States
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 28 ms (Beats 24%)
// Memory     : 59.2 MB (Beats 96%)
// Link       : https://leetcode.com/problems/find-eventual-safe-states/
// ==========================================================

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            list.add(new ArrayList<>());
        }
        int [] indegree = new int [graph.length];
        //in original , edge is from i to ele -- 
        //but in reverse , edges is from ele to i --
        for(int i=0;i<graph.length;i++){
            for(int ele:graph[i]){
                list.get(ele).add(i);
                indegree[i]++;
            }
        }
        Queue < Integer > que = new LinkedList<>();
        List <Integer> safenodes = new ArrayList<>();

        for(int i=0;i<graph.length;i++){
            if(indegree[i]==0){
                que.add(i);
            }
        }
        while(!que.isEmpty()){
            int node = que.peek();
            que.remove();
            safenodes.add(node);
            for(int num:list.get(node)){
                indegree[num]--;
                if(indegree[num] == 0) que.add(num);
            }
        }
        Collections.sort(safenodes);
        return safenodes;
    }
}