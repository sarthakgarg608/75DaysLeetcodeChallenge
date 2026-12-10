class Solution {
    public void dfs(int node,HashMap<Integer,List<Integer>> adj , HashSet<Integer> vis){
        vis.add(node);
        List<Integer> list = adj.get(node);
        for(int i = 0; i < list.size();i++){
            if(!vis.contains(list.get(i))) dfs(list.get(i),adj,vis);
        }
    }
    public int minOperations(int[] nums) {
        HashMap<Integer,List<Integer>> adj = new HashMap<>();

        int l = 0 , r = nums.length-1;
        while(l < r)
        {
            int a = nums[l++] , b = nums[r--];
            if(a == b) continue;

            adj.putIfAbsent(a,new ArrayList<>());
            adj.putIfAbsent(b,new ArrayList<>());

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        // total steps = total nodes - no. of connected components 
        // adj.size() - no. of connected components 
        HashSet<Integer> vis = new HashSet<>();
        int ct = 0;
        for(int key : adj.keySet()){
            if(!vis.contains(key)){
                dfs(key,adj,vis);
                ct++;
            }
            
        }
        return adj.size() - ct;


    }
}