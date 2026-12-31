
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans = new ArrayList<>();
        int m = land.length;
        int n = land[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r2 = i;
                    int c2 = j;
                    while (c2 < n && land[i][c2] == 1)
                        c2++;
                    c2--;
                    while (r2 < m && land[r2][j] == 1)
                        r2++;
                    r2--;
                    ans.add(new int[] { i, j, r2, c2 });
                    for (int r = i; r <= r2; r++) {
                        for (int c = j; c <= c2; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
