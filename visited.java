import java.util.*;

void dfs(int node, boolean[] visited, List<List<Integer>> adj) {
    visited[node] = true;
    System.out.print(node + " ");
    for (int neigh : adj.get(node)) {
        if (!visited[neigh])
            dfs(neigh, visited, adj);
    }
}
