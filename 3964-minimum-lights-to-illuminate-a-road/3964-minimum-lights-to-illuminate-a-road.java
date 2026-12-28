class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        int ans = 0, cover = 0, i = 0;
        while (i < n) {
            cover += diff[i];
            if (cover > 0) {
                i++;
            } else {
                ans++;
                int bulb = Math.min(n - 1, i + 1);
                diff[Math.max(0, bulb - 1)]++;
                diff[Math.min(n, bulb + 2)]--;
                cover++;
                i++;
            }
        }
        return ans;
    }
}