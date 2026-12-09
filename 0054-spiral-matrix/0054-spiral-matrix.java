import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> result = new ArrayList<>();

        int startrow = 0;
        int endrow = matrix.length - 1;

        int startcol = 0;
        int endcol = matrix[0].length - 1;

        while (startrow <= endrow && startcol <= endcol) {

            // 1. Top row: Left to Right
            for (int j = startcol; j <= endcol; j++) {
                result.add(matrix[startrow][j]);
            }
            startrow++;

            // 2. Right column: Top to Bottom
            for (int i = startrow; i <= endrow; i++) {
                result.add(matrix[i][endcol]);
            }
            endcol--;

            // 3. Bottom row: Right to Left
            if (startrow <= endrow) {
                for (int j = endcol; j >= startcol; j--) {
                    result.add(matrix[endrow][j]);
                }
                endrow--;
            }

            // 4. Left column: Bottom to Top
            if (startcol <= endcol) {
                for (int i = endrow; i >= startrow; i--) {
                    result.add(matrix[i][startcol]);
                }
                startcol++;
            }
        }

        return result;
    }
}