class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int arr[] : edges) {
            m.put(arr[0], m.getOrDefault(arr[0], 0) + 1);
            m.put(arr[1], m.getOrDefault(arr[1], 0) + 1);
        }
        int n = edges.length;
        for (Map.Entry<Integer, Integer> entry : m.entrySet()) {
            if (n == entry.getValue())
                return entry.getKey();
        }
        return 1;
    }
}