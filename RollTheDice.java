/*
Roll The Dice
Problem Description

Laila is presented with a challenge involving a dice and a distinctive structure composed of cubes. Her task is to navigate from one cube to another while minimizing the total cost of movement.

The structure is built by sequentially placing cubes adjacent to existing ones - to the left, right, top, or down. The placement steps are provided as input, specifying the existing cube, the new cube, and the direction of placement. Also, before processing the placement steps, order them in ascending order of first cube number followed by next cube number.

Each cube is identified by a unique integer. Once the structure is formed, Laila uses a standard six-faced dice to move between adjacent cubes. The initial values on the top, left, and front faces of the dice are given. To move to a neighbouring cube, she rolls the dice in one of the four cardinal directions (up, down, left, or right). Each roll changes the orientation of the dice, and the number that appears on the new top face determines the cost of that move. Note that the opposite faces of the cube always add up to 7.

Laila may move to an adjacent cube only if one exists in that direction. The goal is to determine the minimum total cost required to reach the destination cube from the source cube.

Constraints:
1 <= number of cubes in the structure <= 50
Cubes may overlap during placement; in such cases, the one which already present should be removed from structure to place the new one.
Initial top face value will not contribute to the cost.

Input:
The first line consists of an integer N denoting the number of cube placements.
The next N lines describe how each cube is placed relative to another, specifying the existing cube, the new cube, and the direction of placement.
The second-to-last line contains two space-separated integers representing the source and destination cubes.
The final line contains three space-separated integers representing the values on the top, left, and front faces of the dice.

Output:
Print a single integer denoting the minimum cost of reaching destination.
*/

import java.util.*;

public class RollTheDice {
    static class Dice {
        int top, left, front, right, back, bottom;

        Dice(int top, int left, int front) {
            this.top = top;
            this.left = left;
            this.front = front;
            this.right = 7 - left;
            this.back = 7 - front;
            this.bottom = 7 - top;
        }

        Dice copy() {
            Dice d = new Dice(0, 0, 0);
            d.top = top; d.left = left; d.front = front;
            d.right = right; d.back = back; d.bottom = bottom;
            return d;
        }

        void rollRight() {
            int t = top;
            top = left;
            left = bottom;
            bottom = right;
            right = t;
        }

        void rollLeft() {
            int t = top;
            top = right;
            right = bottom;
            bottom = left;
            left = t;
        }

        void rollUp() {
            int t = top;
            top = front;
            front = bottom;
            bottom = back;
            back = t;
        }

        void rollDown() {
            int t = top;
            top = back;
            back = bottom;
            bottom = front;
            front = t;
        }
    }

    static class State {
        int x, y, cost;
        Dice dice;
        State(int x, int y, Dice d, int c) {
            this.x = x; this.y = y; this.dice = d; this.cost = c;
        }
    }

    static int getDirectionCode(String dir) {
        switch (dir.toLowerCase()) {
            case "right": return 0;
            case "left": return 1;
            case "up": return 2;
            case "down": return 3;
            default: return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            System.out.println("-1");
            return;
        }

        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("-1");
            return;
        }

        Map<Integer, int[]> cubePos = new HashMap<>();
        Map<String, Integer> posMap = new HashMap<>();

        List<int[]> placements = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int existing = sc.nextInt();
            int newCube = sc.nextInt();
            String dir = sc.next();
            int dCode = getDirectionCode(dir);
            if (dCode == -1) {
                System.out.println("-1");
                return;
            }
            placements.add(new int[]{existing, newCube, dCode});
        }

        // Sort for deterministic order
        placements.sort(Comparator.comparingInt(a -> a[0]));

        // Initialize first cube at (0,0)
        cubePos.put(placements.get(0)[0], new int[]{0, 0});
        posMap.put("0,0", placements.get(0)[0]);

        for (int[] p : placements) {
            int existing = p[0];
            int newCube = p[1];
            int dir = p[2];

            if (!cubePos.containsKey(existing)) continue;

            int[] pos = cubePos.get(existing);
            int x = pos[0], y = pos[1];
            switch (dir) {
                case 0 -> y++;
                case 1 -> y--;
                case 2 -> x--;
                case 3 -> x++;
            }

            String key = x + "," + y;
            if (posMap.containsKey(key)) {
                int old = posMap.get(key);
                cubePos.remove(old);
            }

            cubePos.put(newCube, new int[]{x, y});
            posMap.put(key, newCube);
        }

        int src = sc.nextInt();
        int dest = sc.nextInt();
        int top = sc.nextInt();
        int left = sc.nextInt();
        int front = sc.nextInt();

        if (!cubePos.containsKey(src) || !cubePos.containsKey(dest)) {
            System.out.println("-1");
            return;
        }

        // Simple physical validation
        if (top == left || top == front || left == front ||
            top + left == 7 || top + front == 7 || left + front == 7) {
            System.out.println("-1");
            return;
        }

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.cost));
        Set<String> visited = new HashSet<>();

        int[] start = cubePos.get(src);
        pq.offer(new State(start[0], start[1], new Dice(top, left, front), 0));

        int[][] dirs = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            int[] target = cubePos.get(dest);

            if (cur.x == target[0] && cur.y == target[1]) {
                System.out.println(cur.cost);
                return;
            }

            String key = cur.x + "," + cur.y + "," +
                         cur.dice.top + "," + cur.dice.left + "," + cur.dice.front;
            if (!visited.add(key)) continue;

            for (int i = 0; i < 4; i++) {
                int nx = cur.x + dirs[i][0];
                int ny = cur.y + dirs[i][1];
                String pos = nx + "," + ny;
                if (!posMap.containsKey(pos)) continue;

                Dice newDice = cur.dice.copy();
                switch (i) {
                    case 0 -> newDice.rollRight();
                    case 1 -> newDice.rollLeft();
                    case 2 -> newDice.rollUp();
                    case 3 -> newDice.rollDown();
                }

                pq.offer(new State(nx, ny, newDice, cur.cost + newDice.top));
            }
        }

        System.out.println("-1");
    }
}