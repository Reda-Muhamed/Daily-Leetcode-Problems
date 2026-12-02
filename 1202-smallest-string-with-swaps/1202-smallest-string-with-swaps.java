import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        // creating a graph
        List<List<Integer>> graph = new ArrayList<>();
        int length = s.length();
        for (int i =0; i < length; i++){
            graph.add(new ArrayList<>());
        }
        for (List<Integer> pair : pairs) {
            int n1 = pair.get(0);
            int n2 = pair.get(1);
            graph.get(n1).add(n2);
            graph.get(n2).add(n1);
        }

        boolean[] visited = new boolean[length];
        char[] res = new char[length];
        for (int node = 0; node<length; node++){
            if(!visited[node]){
                List<Integer>component = new ArrayList<>();
                dfs(node, graph, visited, component);

                // wanna sort the component letters
                Collections.sort(component);
                List<Character> temp = new ArrayList<>();
                for (int j = 0; j < component.size(); j++) {
                    temp.add(s.charAt(component.get(j)));
                }
                Collections.sort(temp);
                for (int j = 0; j<component.size();j++) {
                    res[component.get(j)] = temp.get(j);
                }
            }
        }
        return String.copyValueOf(res);

        
    }

    private void dfs(int node, List<List<Integer>> graph, boolean[] visited, List<Integer>component) {
        visited[node] = true;
        component.add(node);
        for (int neighbor : graph.get(node)) {
            if(!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
    }
}