class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int ans = 0;
        int leftMax = height[0];
        int rightMax = height[n - 1];
        int l = 0;
        int r = n - 1;
        while (l < r) {
            if (height[l] < height[r]) {
                l++;
                leftMax = Math.max(leftMax, height[l]);
                ans += Math.max(0, Math.min(leftMax, rightMax) - height[l]);

            } else {
                r--;
                rightMax = Math.max(rightMax, height[r]);
                ans += Math.max(0, Math.min(leftMax, rightMax) - height[r]);

            }
        }
        return ans;
    }
}