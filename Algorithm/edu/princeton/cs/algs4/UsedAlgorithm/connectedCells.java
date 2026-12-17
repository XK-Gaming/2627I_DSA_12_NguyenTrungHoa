package UsedAlgorithm;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class connectedCells {
    public static int solution(List<List<Integer>> input) {
        int rows = input.size();
        int cols = input.get(0).size();

        int[][] grid = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = input.get(i).get(j);
            }
        }

        int max = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    int size = 0;
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[]{r, c});
                    grid[r][c] = 0;

                    while (!stack.isEmpty()) {
                        int[] cell = stack.pop();
                        size++;

                        for (int dx = -1; dx <= 1; dx++) {
                            for (int dy = -1; dy <= 1; dy++) {
                                int nx = cell[0] + dx;
                                int ny = cell[1] + dy;
                                if (nx >= 0 && nx < rows && ny >= 0 && ny < cols
                                        && grid[nx][ny] == 1) {
                                    grid[nx][ny] = 0;
                                    stack.push(new int[]{nx, ny});
                                }
                            }
                        }
                    }
                    max = Math.max(max, size);
                }
            }
        }
        return max;
    }
}