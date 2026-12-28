class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }
        int activeLights = 0;
        int unlitRun = 0;
        int extraBulbs = 0;

        for (int i = 0; i < n; i++) {
            activeLights += diff[i];
            if (activeLights == 0) {
                unlitRun++;
            } else {
                extraBulbs += (unlitRun + 2) / 3;
                unlitRun = 0;
            }
        }
        extraBulbs += (unlitRun + 2) / 3;
        return extraBulbs;
    }
}