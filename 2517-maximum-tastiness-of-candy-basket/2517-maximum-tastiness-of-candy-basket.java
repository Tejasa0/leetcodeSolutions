class Solution {
    public int maximumTastiness(int[] price, int k) {
        int n = price.length;
        Arrays.sort(price);
        int ans = 0;
        int low = 0, high = price[n - 1] - price[0];
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int currCnt = 1;
            int prev = price[0];
            for (int i = 1; i < n; i++) {
                if (price[i] - prev >= mid) {
                    currCnt++;
                    prev = price[i];
                }
            }
            if (currCnt >= k) {
                ans = Math.max(ans, mid);
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
}