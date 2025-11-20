/*
Mirror Math
Problem Description

Ravi, a curious schoolboy, enjoys playing with mirrors. One day, he discovered a seven-segment display and a mirror, which inspired him to invent a game called Mirror Math.

In Mirror Math, Ravi experiments by placing a mirror on one of the four sides — left, right, top, or bottom — of each digit in a number displayed on a seven-segment display. He observes the reflection as seen from the bottom. If the reflection forms a valid digit, he keeps it; otherwise, he discards it. Sometimes, he skips the mirroring step and simply keeps the original digit.

After processing all digits in this way, Ravi collects all valid digits and arranges them to form the smallest possible number.

Given:
- An original number.
- A string indicating the mirror placement for each digit. Each character in the string corresponds to a digit and specifies the mirror's position:
  L: Mirror on the left side
  R: Mirror on the right side
  U: Mirror on the top side
  D: Mirror on the bottom side
  S: Skip mirroring; use the digit as-is

Your task is to extract all valid digits after mirroring (or skipping), and then use them to form and print the smallest possible number.

Constraints:
1 <= length of digits <= 1000
The number and the mirror placement string will have the same length.
A standard seven-segment display system is used for the numbers.
The formed number should not contain leading zeros (except for the number 0 itself).

Input:
The first line contains the original number chosen by Ravi.
The second line contains a string of the same length, made up of the characters L, R, U, D, and S, indicating the mirror placement for each digit.

Output:
Print a single integer: the smallest number that can be formed using all valid digits obtained from the mirroring process.
*/

import java.util.*;

public class MirrorMath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            System.out.println("0");
            return;
        }
        String number = sc.nextLine();
        if (!sc.hasNextLine()) {
            System.out.println("0");
            return;
        }
        String mirrors = sc.nextLine();
        
        if (number.isEmpty() || mirrors.isEmpty() || number.length() != mirrors.length()) {
            System.out.println("0");
            return;
        }
        
        int[][] mirrorMap = {
            {0, 1, 5, -1, -1, 2, -1, -1, 8, -1},
            {0, 1, 5, -1, -1, 2, -1, -1, 8, -1},
            {0, 1, -1, -1, -1, -1, -1, -1, 8, 6},
            {0, 1, 5, -1, -1, 2, 9, -1, 8, -1}
        };
        
        List<Integer> validDigits = new ArrayList<>();
        
        for (int i = 0; i < number.length(); i++) {
            int digit = number.charAt(i) - '0';
            char mirror = mirrors.charAt(i);
            
            if (mirror == 'S') {
                validDigits.add(digit);
            } else {
                int dir = mirror == 'L' ? 0 : mirror == 'R' ? 1 : mirror == 'U' ? 2 : 3;
                int reflected = mirrorMap[dir][digit];
                if (reflected != -1) {
                    validDigits.add(reflected);
                }
            }
        }
        
        Collections.sort(validDigits);
        
        StringBuilder result = new StringBuilder();
        boolean leadingZero = true;
        for (int d : validDigits) {
            if (d != 0 || !leadingZero) {
                result.append(d);
                leadingZero = false;
            }
        }
        
        System.out.println(result.length() == 0 ? "0" : result.toString());
    }
}