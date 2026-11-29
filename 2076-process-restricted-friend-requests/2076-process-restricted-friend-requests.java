class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } 
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        } 
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean canMerge(int u, int v, int[][] restrictions) {

        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return true;
        }

        for (int[] r : restrictions) {

            int px = find(r[0]);
            int py = find(r[1]);

            if ((px == pu && py == pv) ||
                (px == pv && py == pu)) {
                return false;
            }
        }

        union(u, v);
        return true;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            result[i] = canMerge(u, v, restrictions);
        }

        return result;
    }
}