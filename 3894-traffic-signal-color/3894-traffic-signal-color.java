class Solution {
    public String trafficSignal(int timer) {
        String[] s = { "Invalid", "Green", "Orange", "Red" };
        return s[(timer == 0 ? 1 : 0) + (timer == 30 ? 2 : 0) + ((timer > 30 && timer < 91) ? 3 : 0)];
    }
}