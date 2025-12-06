
    import java.util.*;

class Pair {
    int x, y;
    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Main {
    public static void main(String[] args) {
        int N = 4, M = 4;
        char[][] grid = {{'X', 'O', 'O', 'O'},
                         {'O', 'Y', 'O', 'Y'},
                         {'X', 'X', 'O', 'O'},
                         {'O', 'Y', 'O', 'O'}};
        int minDist = getMinDist(N, M, grid);
        System.out.println(minDist);  // Output: 1
    }
    
    public static int getMinDist(int N, int M, char[][] grid) {
        int[] dx = {1, 0, -1, 0};
        int[] dy = {0, 1, 0, -1};
        boolean[][] visited = new boolean[N][M];
        Queue<Pair> queue = new LinkedList<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == 'X') {
                    queue.offer(new Pair(i, j));
                    visited[i][j] = true;
                }
            }
        }
        int minDist = Integer.MAX_VALUE;
        while (!queue.isEmpty()) {
            Pair curr = queue.poll();
            int x = curr.x;
            int y = curr.y;
            if (grid[x][y] == 'Y') {
                minDist = Math.min(minDist, Math.abs(x - curr.x) + Math.abs(y - curr.y));
            }
            for (int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];
                if (nx >= 0 && nx < N && ny >= 0 && ny < M && !visited[nx][ny] && grid[nx][ny] != 'O') {
                    visited[nx][ny] = true;
                    queue.offer(new Pair(nx, ny));
                }
            }
        }
        return minDist;
    }
}

    
