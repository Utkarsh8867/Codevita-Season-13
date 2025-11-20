/*
BrickWall
Problem Description

You are given a grid representing a wall made of bricks. The grid contains:
- 'S': Starting position
- 'D': Destination position  
- 'G': Green bricks (cost 1 to pass through)
- 'R': Red bricks (cannot pass through)
- Other characters: Free path (cost 0 to pass through)

The grid may be compressed using run-length encoding (e.g., "3G" means "GGG").

Find the minimum cost to reach from S to D, where you can move up, down, left, or right.
If no path exists, return -1.
*/

/*
The Brick Wall
Problem Description

A plumber needs to install pipelines on a brick wall. To do this, some bricks must be broken to fit the pipes.

There are two types of bricks in the wall:
- Red Bricks (R): Hard to break.
- Green Bricks (G): Easy to break.

The plumber will only break Green Bricks to make the job easier. The wall is represented as a square grid, with each brick type and its length specified (e.g., "3R" means a Red Brick of length equal to three unit Bricks). The wall also includes a Source (S) where the pipe starts and a Destination (D) where it ends.

Pipes can be laid either vertically or horizontally, moving from the current brick to any adjacent Green Brick (up, down, left, or right). The goal is to find the minimum number of Green Bricks that must be broken to connect the source to the destination. Red Bricks cannot be used.

Constraints:
3 <= N <= 25

Input:
The first line contains N, the size of the wall (N x N).
The next N lines describe the wall layout using the notation above.

Output:
Print a single integer: the least number of Green Bricks that need to be broken.
*/

import java.util.*;

public class BrickWall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            System.out.println(-1);
            return;
        }
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println(-1);
            return;
        }
        sc.nextLine();
        
        List<String> rows = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            rows.add(sc.nextLine());
        }
        
        List<List<Character>> grid = new ArrayList<>();
        int srcRow = -1, srcCol = -1, destRow = -1, destCol = -1;
        
        for (int i = 0; i < n; i++) {
            String line = rows.get(i);
            List<Character> row = new ArrayList<>();
            
            for (int j = 0; j < line.length(); ) {
                if (Character.isDigit(line.charAt(j))) {
                    int num = 0;
                    while (j < line.length() && Character.isDigit(line.charAt(j))) {
                        num = num * 10 + (line.charAt(j) - '0');
                        j++;
                    }
                    if (j < line.length()) {
                        char type = line.charAt(j);
                        for (int k = 0; k < num; k++) {
                            row.add(type);
                            if (type == 'S') {
                                srcRow = i;
                                srcCol = row.size() - 1;
                            } else if (type == 'D') {
                                destRow = i;
                                destCol = row.size() - 1;
                            }
                        }
                        j++;
                    }
                } else {
                    char type = line.charAt(j);
                    row.add(type);
                    if (type == 'S') {
                        srcRow = i;
                        srcCol = row.size() - 1;
                    } else if (type == 'D') {
                        destRow = i;
                        destCol = row.size() - 1;
                    }
                    j++;
                }
            }
            grid.add(row);
        }
        
        if (srcRow == -1 || destRow == -1) {
            System.out.println(-1);
            return;
        }
        
        int maxCols = 0;
        for (List<Character> row : grid) {
            maxCols = Math.max(maxCols, row.size());
        }
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        int[][] dist = new int[n][maxCols];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        
        pq.offer(new int[]{srcRow, srcCol, 0});
        dist[srcRow][srcCol] = 0;
        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int r = curr[0], c = curr[1], cost = curr[2];
            
            if (r == destRow && c == destCol) {
                System.out.println(cost);
                return;
            }
            
            if (cost > dist[r][c]) continue;
            
            for (int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                if (nr >= 0 && nr < n && nc >= 0 && nc < grid.get(nr).size() && 
                    grid.get(nr).get(nc) != 'R') {
                    
                    int newCost = cost + (grid.get(nr).get(nc) == 'G' ? 1 : 0);
                    if (newCost < dist[nr][nc]) {
                        dist[nr][nc] = newCost;
                        pq.offer(new int[]{nr, nc, newCost});
                    }
                }
            }
        }
        
        System.out.println(-1);
    }
}