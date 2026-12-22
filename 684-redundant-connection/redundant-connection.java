class Solution {

    int[] parent;

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;
        parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            int parentU = find(u);
            int parentV = find(v);

            if (parentU == parentV) {
                return edge;
            }

            parent[parentU] = parentV;
        }

        return new int[0];
    }

    public int find(int x) {

        if (parent[x] == x) {
            return x;
        }

        return find(parent[x]);
    }
}