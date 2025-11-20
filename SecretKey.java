/*
SecretKey
Problem Description

Rupa was on the internet when she found a tough challenge called "Can you guess the Secret Key?" Let's see what it is.

In this challenge, Rupa is presented with an N×M grid of English letters. Hidden in this grid is a secret key, a word of length T. The key can start at any cell, and each next letter must be reached by moving exactly one step up, down, left, or right (no diagonals), without revisiting any cell. Each move takes one second, so the first letter is at time 1, the second at time 2, and so on.

Instead of the exact positions of the key's letters, you are given clues. Each clue tells you that at time t, the next letter is not in a specific sub grid (from (x1, y1) to (x2, y2), 1-based indexing).

Using these clues, Rupa needs to deduce the secret key from the grid. Help Rupa.

Your task:
- If the clues uniquely determine the secret key, print the key.
- If there are multiple possible keys, or if any letter cannot be found based on the clues, print "Not enough clues".

Constraints:
1 <= N, M <= 25
1 <= T <= 25
1 <= I <= 30
The grid will have only alphabets of any case.
*/

import java.util.*;

public class SecretKey {
    static int N, M, T;
    static char[][] grid;
    static Set<String> validKeys = new HashSet<>();
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            System.out.println("Not enough clues");
            return;
        }
        N = sc.nextInt();
        if (!sc.hasNextInt()) {
            System.out.println("Not enough clues");
            return;
        }
        M = sc.nextInt();
        
        if (N <= 0 || M <= 0) {
            System.out.println("Not enough clues");
            return;
        }
        
        grid = new char[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = sc.next().charAt(0);
            }
        }
        
        T = sc.nextInt();
        int I = sc.nextInt();
        

        Map<Integer, List<int[]>> clues = new HashMap<>();
        for (int i = 0; i < I; i++) {
            int t = sc.nextInt();
            int x1 = sc.nextInt() - 1;
            int y1 = sc.nextInt() - 1;
            int x2 = sc.nextInt() - 1;
            int y2 = sc.nextInt() - 1;
            
            clues.computeIfAbsent(t, k -> new ArrayList<>()).add(new int[]{x1, y1, x2, y2});
        }
        

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (isValidPosition(i, j, 1, clues)) {
                    boolean[][] visited = new boolean[N][M];
                    visited[i][j] = true;
                    dfs(i, j, 1, "" + grid[i][j], visited, clues);
                }
            }
        }
        
        if (validKeys.size() == 1) {
            System.out.println(validKeys.iterator().next());
        } else {
            System.out.println("Not enough clues");
        }
    }
    
    static void dfs(int x, int y, int time, String key, boolean[][] visited, Map<Integer, List<int[]>> clues) {
        if (time == T) {
            validKeys.add(key);
            return;
        }
        
        for (int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];
            
            if (nx >= 0 && nx < N && ny >= 0 && ny < M && !visited[nx][ny]) {
                if (isValidPosition(nx, ny, time + 1, clues)) {
                    visited[nx][ny] = true;
                    dfs(nx, ny, time + 1, key + grid[nx][ny], visited, clues);
                    visited[nx][ny] = false;
                }
            }
        }
    }
    
    static boolean isValidPosition(int x, int y, int time, Map<Integer, List<int[]>> clues) {
        if (!clues.containsKey(time)) return true;
        
        for (int[] rect : clues.get(time)) {
            int x1 = rect[0], y1 = rect[1], x2 = rect[2], y2 = rect[3];
            if (x >= x1 && x <= x2 && y >= y1 && y <= y2) {
                return false;
            }
        }
        return true;
    }
}