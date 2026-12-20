
import java.util.*;

class Solution {

    int timer = 1;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {

        // Create adjacency list
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph
        for (List<Integer> edge : connections) {
            int u = edge.get(0);
            int v = edge.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] tin = new int[n];
        int[] low = new int[n];

        List<List<Integer>> bridges = new ArrayList<>();

        // Start DFS
        dfs(0, -1, adj, tin, low, bridges);

        return bridges;
    }

    void dfs(int node, int parent,
             List<List<Integer>> adj,
             int[] tin, int[] low,
             List<List<Integer>> bridges) {

        tin[node] = low[node] = timer++;

        for (int neighbor : adj.get(node)) {

            // Ignore parent
            if (neighbor == parent) {
                continue;
            }

            // If not visited
            if (tin[neighbor] == 0) {

                dfs(neighbor, node, adj, tin, low, bridges);

                low[node] = Math.min(low[node], low[neighbor]);

                // Check bridge condition
                if (low[neighbor] > tin[node]) {
                    bridges.add(Arrays.asList(node, neighbor));
                }

            } else {
                // Back edge
                low[node] = Math.min(low[node], tin[neighbor]);
            }
        }
    }
}
