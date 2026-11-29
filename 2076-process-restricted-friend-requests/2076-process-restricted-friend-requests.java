
class Solution {

    int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u, parent);
            int pv = find(v, parent);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = find(r[0], parent);
                int y = find(r[1], parent);

                if ((x == pu && y == pv) ||
                    (x == pv && y == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
