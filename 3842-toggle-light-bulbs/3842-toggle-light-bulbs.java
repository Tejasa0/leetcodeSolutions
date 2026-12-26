class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int arr[] = new int[101];
        Arrays.fill(arr, -1);
        for (int i : bulbs) {
            arr[i] = -1 * arr[i];
        }
        List<Integer> ans = new ArrayList();
        for (int i = 1; i < 101; i++) {
            if (arr[i] != -1)
                ans.add(i);
        }
        return ans;
    }
}