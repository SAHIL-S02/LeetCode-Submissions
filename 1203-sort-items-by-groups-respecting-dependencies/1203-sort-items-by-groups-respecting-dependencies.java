import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Total number of groups
        int totalGroups = m;

        // Graphs and indegree arrays
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[totalGroups];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        // Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency
                itemGraph[prev].add(i);
                itemIndegree[i]++;

                // Group dependency
                int prevGroup = group[prev];
                int currGroup = group[i];

                if (prevGroup != currGroup) {
                    groupGraph[prevGroup].add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }

        // Topological sorting of items
        List<Integer> sortedItems =
            topologicalSort(itemGraph, itemIndegree, n);

        // Topological sorting of groups
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree, totalGroups);

        // Check for cycles
        if (sortedItems.size() != n ||
            sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        // Group items according to their sorted order
        List<Integer>[] groupItems = new ArrayList[totalGroups];

        for (int i = 0; i < totalGroups; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int item : sortedItems) {
            groupItems[group[item]].add(item);
        }

        // Construct final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : groupItems[g]) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
        List<Integer>[] graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph[node]) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}