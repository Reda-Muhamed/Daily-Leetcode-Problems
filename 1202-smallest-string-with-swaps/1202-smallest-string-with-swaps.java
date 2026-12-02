import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        
        int n = s.length();
        List<List<Integer>> graph = new ArrayList<>();
        for (int i=0;i<n;i++) {
            graph.add(new ArrayList<Integer>());
        }

        for (List<Integer> pair: pairs) {
            int a = pair.get(0);
            int b = pair.get(1);
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        boolean[] visited = new boolean[n];
        char[] result = s.toCharArray();
        for (int i = 0;i<n; i++){
            if(!visited[i]) {
                List<Integer> component = new ArrayList<Integer>() ;
                
                dfs(i, graph, visited, component);

                List<Character> chars = new ArrayList<>();
                for (int idx : component) {
                    chars.add(s.charAt(idx));
                }
                Collections.sort(component);
                Collections.sort(chars);
                for (int k = 0; k < component.size(); k++) {
                    result[component.get(k)] = chars.get(k);
                }
            }
        }
        return new String(result);
        
    
    }

    private void dfs(int node, List<List<Integer>> graph, boolean[] visited, List<Integer> component) {
        visited[node] = true;
        component.add(node);
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
        
    }
}