import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Give every ungrouped item its own group
        int total = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = total++;
        }

        List<Integer>[] itemAdj = new List[n];
        List<Integer>[] groupAdj = new List[total];
        for (int i = 0; i < n; i++) itemAdj[i] = new ArrayList<>();
        for (int g = 0; g < total; g++) groupAdj[g] = new ArrayList<>();

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[total];

        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemAdj[b].add(i);
                itemIndeg[i]++;
                if (group[b] != group[i]) {
                    groupAdj[group[b]].add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndeg);
        List<Integer> groupOrder = topoSort(total, groupAdj, groupIndeg);
        if (itemOrder.size() < n || groupOrder.size() < total) return new int[0];

        // Bucket items by group, preserving item topological order
        List<Integer>[] byGroup = new List[total];
        for (int g = 0; g < total; g++) byGroup[g] = new ArrayList<>();
        for (int item : itemOrder) byGroup[group[item]].add(item);

        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : byGroup[g]) res[idx++] = item;
        }
        return res;
    }

    // Kahn's algorithm. Result is shorter than `count` if a cycle exists.
    private List<Integer> topoSort(int count, List<Integer>[] adj, int[] indeg) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indeg[i] == 0) queue.add(i);
        }
        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj[u]) {
                if (--indeg[v] == 0) queue.add(v);
            }
        }
        return order;
    }
}