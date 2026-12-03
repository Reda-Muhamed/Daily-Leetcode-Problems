import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        long groupsCount = Arrays.stream(group).boxed().filter(e -> e == -1).count() + m;

        // list for groups elements like 0 -> [6,4,3]
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < groupsCount; i++) {
            groupItems.add(new ArrayList<>());
        }
        int nextGroup = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroup++;
            }
            groupItems.get(group[i]).add(i);
        }

        // graph for groups
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < groupsCount; i++) {
            groupGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            List<Integer> beforeI = beforeItems.get(i);
            for (int before = 0; before < beforeI.size(); before++) {
                if (group[beforeI.get(before)] != group[i]) {
                    groupGraph.get(group[beforeI.get(before)]).add(group[i]);
                }
            }
        }

        // graph for items
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int el : beforeItems.get(i)) {
                itemGraph.get(el).add(i);
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, n);
        List<Integer> groupOrder = topoSort(groupGraph, (int) groupsCount);
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        int[] itemPos = new int[n];
        for (int i = 0; i < itemOrder.size(); i++) {
            itemPos[itemOrder.get(i)] = i;
        }
        for (List<Integer> items : groupItems) {
            items.sort((a, b) -> itemPos[a] - itemPos[b]);
        }

        int[] ans = new int[n];
        int k = 0;
        for (int g : groupOrder) {
            for (int item : groupItems.get(g)) {
                ans[k++] = item;
            }
        }
        return ans;

    }

    private List<Integer> topoSort(List<List<Integer>> graph, int n) {

        int[] indegree = new int[n];

        // count the arrows in
        for (int i = 0; i < n; i++) {
            for (int neighbour : graph.get(i))
                indegree[neighbour]++;
        }

        // if the indegree has 0 -> mean it is free node so we can start with it
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> res = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            res.add(node);
            for (int neighbour : graph.get(node)) {
                indegree[neighbour]--;
                if (indegree[neighbour] == 0) {
                    queue.add(neighbour);
                }
            }
        }

        if (res.size()!=n) {
            return new ArrayList<>();
        }
        return res;
    }
}