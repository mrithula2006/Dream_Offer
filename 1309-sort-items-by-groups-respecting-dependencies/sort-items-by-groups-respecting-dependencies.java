
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if (group[i] != group[prev]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topo(groupGraph, groupIndegree);
        List<Integer> itemOrder = topo(itemGraph, itemIndegree);

        if (groupOrder.size() != m || itemOrder.size() != n) {
            return new int[0];
        }

        List<Integer>[] groups = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groups[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            groups[group[item]].add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groups[g]) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topo(List<Integer>[] graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            result.add(curr);

            for (int next : graph[curr]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
