class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int ans = 0;
        int leftMax = height[0];
        int rightMax = height[n - 1];
        int l = 0;
        int r = n - 1;
        while (l <= r) {
            if (height[l] < height[r]) {
                leftMax = Math.max(leftMax, height[l]);
                ans += leftMax - height[l];
                l++;
            } else {
                rightMax = Math.max(rightMax, height[r]);
                ans += rightMax - height[r];
                r--;
            }
        }
        return ans;
    }
}