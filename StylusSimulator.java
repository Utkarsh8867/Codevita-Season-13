/*
Stylus Simulator
Problem Description

Simulate a stylus drawing rectangles on a canvas with the following operations:
- draw: Add a new rectangle if it doesn't overlap with existing ones and is within bounds
- remove: Remove an existing rectangle with exact coordinates
- extend: Increase the size of an existing rectangle if possible
- shrink: Decrease the size of an existing rectangle

Invalid operations are printed as output.

Constraints:
M, N > 0 (canvas dimensions)
C >= 0 (number of commands)
Rectangle dimensions must be positive

Input:
First line: M N C (canvas height, width, number of commands)
Next C lines: operation x y w h (operation type and rectangle parameters)

Output:
Invalid commands followed by the final count of rectangles.
*/

import java.util.*;

public class StylusSimulator {

    static class Rectangle {
        int x, y, w, h;

        Rectangle(int x, int y, int w, int h) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }

        boolean overlaps(Rectangle other) {
            // Touching edges are not considered overlapping
            return !(x + w <= other.x || other.x + other.w <= x ||
                     y + h <= other.y || other.y + other.h <= y);
        }

        boolean isWithinBounds(int M, int N) {
            return x >= 0 && y >= 0 && x + w <= N && y + h <= M;
        }

        boolean equalsRect(Rectangle other) {
            return x == other.x && y == other.y && w == other.w && h == other.h;
        }

        @Override
        public String toString() {
            return "(" + x + "," + y + "," + w + "," + h + ")";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            System.out.println("0");
            return;
        }

        int M = sc.nextInt();
        if (!sc.hasNextInt()) {
            System.out.println("0");
            return;
        }

        int N = sc.nextInt();
        if (!sc.hasNextInt()) {
            System.out.println("0");
            return;
        }

        int C = sc.nextInt();
        sc.nextLine();

        if (M <= 0 || N <= 0 || C < 0) {
            System.out.println("0");
            return;
        }

        List<Rectangle> rectangles = new ArrayList<>();

        for (int i = 0; i < C; i++) {
            if (!sc.hasNextLine()) break;
            String commandLine = sc.nextLine().trim();
            if (commandLine.isEmpty()) continue;

            String[] parts = commandLine.split(" ");
            String action = parts[0];

            // Validate argument count
            if (parts.length != 5) {
                System.out.println(commandLine);
                continue;
            }

            try {
                int x = Integer.parseInt(parts[1]);
                int y = Integer.parseInt(parts[2]);
                int w = Integer.parseInt(parts[3]);
                int h = Integer.parseInt(parts[4]);

                if (w <= 0 || h <= 0) {
                    System.out.println(commandLine);
                    continue;
                }

                switch (action) {
                    case "draw" -> handleDraw(rectangles, M, N, x, y, w, h, commandLine);
                    case "remove" -> handleRemove(rectangles, x, y, w, h, commandLine);
                    case "extend" -> handleExtend(rectangles, M, N, x, y, w, h, commandLine);
                    case "shrink" -> handleShrink(rectangles, x, y, w, h, commandLine);
                    default -> System.out.println(commandLine); // Invalid action
                }

            } catch (NumberFormatException e) {
                System.out.println(commandLine); // Invalid numeric input
            }
        }

        System.out.println(rectangles.size());
    }

    private static void handleDraw(List<Rectangle> rects, int M, int N, int x, int y, int w, int h, String cmd) {
        Rectangle newRect = new Rectangle(x, y, w, h);
        if (!newRect.isWithinBounds(M, N)) {
            System.out.println(cmd);
            return;
        }
        for (Rectangle r : rects) {
            if (newRect.overlaps(r)) {
                System.out.println(cmd);
                return;
            }
        }
        rects.add(newRect);
    }

    private static void handleRemove(List<Rectangle> rects, int x, int y, int w, int h, String cmd) {
        Rectangle target = new Rectangle(x, y, w, h);
        boolean removed = rects.removeIf(r -> r.equalsRect(target));
        if (!removed) System.out.println(cmd);
    }

    private static void handleExtend(List<Rectangle> rects, int M, int N, int x, int y, int w, int h, String cmd) {
        Rectangle target = null;
        int idx = -1;
        for (int i = 0; i < rects.size(); i++) {
            if (rects.get(i).x == x && rects.get(i).y == y) {
                target = rects.get(i);
                idx = i;
                break;
            }
        }

        if (target == null) {
            System.out.println(cmd);
            return;
        }

        if (w < target.w || h < target.h) {
            System.out.println(cmd);
            return;
        }

        Rectangle newRect = new Rectangle(x, y, w, h);
        if (!newRect.isWithinBounds(M, N)) {
            System.out.println(cmd);
            return;
        }

        for (int i = 0; i < rects.size(); i++) {
            if (i != idx && newRect.overlaps(rects.get(i))) {
                System.out.println(cmd);
                return;
            }
        }

        rects.set(idx, newRect);
    }

    private static void handleShrink(List<Rectangle> rects, int x, int y, int w, int h, String cmd) {
        Rectangle target = null;
        int idx = -1;
        for (int i = 0; i < rects.size(); i++) {
            if (rects.get(i).x == x && rects.get(i).y == y) {
                target = rects.get(i);
                idx = i;
                break;
            }
        }

        if (target == null || w > target.w || h > target.h || w <= 0 || h <= 0) {
            System.out.println(cmd);
            return;
        }

        rects.set(idx, new Rectangle(x, y, w, h));
    }
}
