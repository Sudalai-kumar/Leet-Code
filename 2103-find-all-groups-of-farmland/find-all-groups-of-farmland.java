class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        boolean[][] visited = new boolean[n][m];
        ArrayList<int[]> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    int[] rc = rightCorner(i, j, land, visited, n, m);
                    int[] rec = {i, j, rc[0], rc[1]};
                    res.add(rec);
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
    private int[] rightCorner(int i, int j, int[][] land,boolean[][] visited, int n, int m) {
        if (i < 0 || i >= n || j < 0 || j >= m ||
            visited[i][j] || land[i][j] == 0) {
            return new int[]{-1, -1};
        }
        visited[i][j] = true;
        int[] rc = {i, j};
        int[] down = rightCorner(i + 1, j, land, visited, n, m);
        int[] right = rightCorner(i, j + 1, land, visited, n, m);
        if (down[0] > rc[0] ||
            (down[0] == rc[0] && down[1] > rc[1])) {
            rc = down;
        }
        if (right[0] > rc[0] ||
            (right[0] == rc[0] && right[1] > rc[1])) {
            rc = right;
        }
        return rc;
    }
}