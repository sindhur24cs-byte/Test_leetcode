import java.util.*;

class Solution {
    private int timer = 0;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int m = connections.size();
        int[] uArr = new int[m];
        int[] vArr = new int[m];
        int[] deg = new int[n];

        int idx = 0;
        for (List<Integer> e : connections) {
            int u = e.get(0);
            int v = e.get(1);
            uArr[idx] = u;
            vArr[idx] = v;
            deg[u]++;
            deg[v]++;
            idx++;
        }

        int[] start = new int[n];
        int[] end = new int[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            start[i] = cur;
            end[i] = cur;
            cur += deg[i];
        }

        int[] adj = new int[m * 2];
        for (int i = 0; i < m; i++) {
            int u = uArr[i];
            int v = vArr[i];
            adj[end[u]++] = v;
            adj[end[v]++] = u;
        }

        int[] disc = new int[n];
        int[] low = new int[n];
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (disc[i] == 0) {
                dfs(i, -1, start, end, adj, disc, low, ans);
            }
        }
        return ans;
    }

    private void dfs(int u, int parent, int[] start, int[] end, int[] adj,
                     int[] disc, int[] low, List<List<Integer>> ans) {
        disc[u] = low[u] = ++timer;
        int s = start[u];
        int e = end[u];
        for (int i = s; i < e; i++) {
            int v = adj[i];
            if (v == parent) continue;
            if (disc[v] == 0) {
                dfs(v, u, start, end, adj, disc, low, ans);
                if (low[v] < low[u]) low[u] = low[v];
                if (low[v] > disc[u]) {
                    ans.add(Arrays.asList(u, v));
                }
            } else if (disc[v] < low[u]) {
                low[u] = disc[v];
            }
        }
    }
}