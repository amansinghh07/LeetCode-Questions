
class Solution {

    int[] parent;
    int[] size;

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

        if (size[px] < size[py]) {
            int temp = px;
            px = py;
            py = temp;
        }

        parent[py] = px;
        size[px] += size[py];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same component.
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check whether merging violates any restriction.
            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == pu && b == pv) ||
                    (a == pv && b == pu)) {

                    valid = false;
                    break;
                }
            }

            // Merge only if no restriction is violated.
            if (valid) {
                union(pu, pv);
                result[i] = true;
            }
        }

        return result;
    }
}
