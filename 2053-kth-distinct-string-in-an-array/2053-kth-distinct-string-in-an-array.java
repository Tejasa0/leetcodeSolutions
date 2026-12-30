class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> m = new HashMap<>();
        for (String s : arr) {
            m.put(s, m.getOrDefault(s, 0) + 1);
        }
        int cnt = 0;
        boolean flag = false;
        String ans = "";
        int i = 1;
        for (String s : arr) {
            if (m.get(s) == 1) {
                if (!flag) {
                    flag = true;

                }
                if (i == k && flag)
                    ans = s;
                cnt++;
                if (cnt >= k)
                    return ans;
                i++;
            }

        }
        return ans;
    }
}