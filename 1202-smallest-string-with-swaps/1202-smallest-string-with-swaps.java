import java.util.*;

class Solution {
    private int[] parent;
    private int[] size;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        // One min-heap of characters per component (indexed by root)
        PriorityQueue<Character>[] heaps = new PriorityQueue[n];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            if (heaps[root] == null) heaps[root] = new PriorityQueue<>();
            heaps[root].add(s.charAt(i));
        }

        // Indices go in increasing order, so each gets the smallest remaining char of its component
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append(heaps[find(i)].poll());
        }
        return sb.toString();
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression (halving)
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;
        if (size[ra] < size[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        size[ra] += size[rb];
    }
}