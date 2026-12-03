class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped items (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize graphs and indegree arrays for both items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Build the dependency graphs
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // Group dependency: group[prev] -> group[curr] (if different groups)
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Perform topological sort on groups and items independently
        List<Integer> sortedGroups = topologicalSort(groupGraph, groupIndegree);
        List<Integer> sortedItems = topologicalSort(itemGraph, itemIndegree);

        // If a cycle exists in either graph, no valid ordering is possible
        if (sortedGroups.isEmpty() || sortedItems.isEmpty()) {
            return new int[0];
        }

        // 5. Bucket sorted items into their respective groups
        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : sortedItems) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 6. Combine items following the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : sortedGroups) {
            for (int item : orderedGroups.getOrDefault(grp, Collections.emptyList())) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == graph.size() ? order : Collections.emptyList();
    }
}