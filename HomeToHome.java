/*
Home to Home
Problem Description

Find the number of unique cycles that start and end at a given house position in a graph of connected houses.
The graph is represented by bidirectional connections between house coordinates.

Constraints:
N >= 0 (number of connections)
House coordinates are integers

Input:
First line: N (number of connections)
Next N lines: x1 y1 x2 y2 (coordinates of connected houses)
Last line: sx sy (starting house coordinates)

Output:
Number of unique cycles starting and ending at the given house.
*/

import java.util.*;

public class HomeToHome {
    static Map<String, List<String>> graph = new HashMap<>();
    static Set<String> uniqueCycles = new HashSet<>();
    static String startHouse;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            System.out.println("0");
            return;
        }

        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("0");
            return;
        }

        // Build graph (bidirectional)
        for (int i = 0; i < n; i++) {
            int x1 = sc.nextInt(), y1 = sc.nextInt();
            int x2 = sc.nextInt(), y2 = sc.nextInt();
            String p1 = x1 + "," + y1;
            String p2 = x2 + "," + y2;

            graph.computeIfAbsent(p1, k -> new ArrayList<>()).add(p2);
            graph.computeIfAbsent(p2, k -> new ArrayList<>()).add(p1);
        }

        int sx = sc.nextInt(), sy = sc.nextInt();
        startHouse = sx + "," + sy;

        if (!graph.containsKey(startHouse)) {
            System.out.println("0");
            return;
        }

        // Start DFS from the house
        findCycles(startHouse, startHouse, new HashSet<>(), new ArrayList<>());

        System.out.println(uniqueCycles.size());
    }

    // Depth-first search with proper backtracking
    static void findCycles(String node, String start, Set<String> visited, List<String> path) {
        visited.add(node);
        path.add(node);

        for (String neighbor : graph.getOrDefault(node, Collections.emptyList())) {
            if (neighbor.equals(start) && path.size() > 2) {
                // Found a valid cycle
                String canonical = normalizeCycle(new ArrayList<>(path));
                uniqueCycles.add(canonical);
            } else if (!visited.contains(neighbor)) {
                findCycles(neighbor, start, visited, path);
            }
        }

        visited.remove(node);
        path.remove(path.size() - 1);
    }

    // Normalize a cycle to ensure unique representation
    static String normalizeCycle(List<String> cycle) {
        // To make it a proper cycle representation
        cycle = new ArrayList<>(cycle);
        Collections.sort(cycle); // for consistent rotation starting point
        String forward = String.join("->", cycle);
        List<String> reversed = new ArrayList<>(cycle);
        Collections.reverse(reversed);
        String backward = String.join("->", reversed);

        // Use lexicographically smaller version
        return forward.compareTo(backward) < 0 ? forward : backward;
    }
}
