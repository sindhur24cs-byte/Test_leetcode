
class Solution {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        int[][] ans = new int[pairs.length][2];

        int index = 0;

        for (int i = path.size() - 1; i > 0; i--) {
            ans[index][0] = path.get(i);
            ans[index][1] = path.get(i - 1);
            index++;
        }

        return ans;
    }

    public void dfs(int node) {

        List<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.remove(edges.size() - 1);

            dfs(next);
        }

        path.add(node);
    }
}
