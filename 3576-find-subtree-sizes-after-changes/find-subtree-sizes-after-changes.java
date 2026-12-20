
import java.util.*;

class Solution {
    List<Integer>[] tree;
    int[] newParent;
    int[] last;
    List<Integer> order;
    String s;

    void dfs(int node, int p) {
        int c = s.charAt(node) - 'a';
        int old = last[c];

        newParent[node] = old == -1 ? p : old;
        last[c] = node;

        order.add(node);

        for (int child : tree[node]) {
            dfs(child, node);
        }

        last[c] = old;
    }

    public int[] findSubtreeSizes(int[] parent, String str) {
        int n = parent.length;
        s = str;

        tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            tree[parent[i]].add(i);
        }

        newParent = new int[n];
        last = new int[26];
        Arrays.fill(last, -1);

        order = new ArrayList<>();

        dfs(0, -1);

        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        for (int i = order.size() - 1; i > 0; i--) {
            int node = order.get(i);
            ans[newParent[node]] += ans[node];
        }

        return ans;
    }
}
