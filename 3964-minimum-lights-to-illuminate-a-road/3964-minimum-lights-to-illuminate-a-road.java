class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // Step 1: Build difference array
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);

                diff[left]++;
                diff[right]--;
            }
        }

        // Step 2: Calculate illuminated positions
        int coverage = 0;
        int dark = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0) {
                // Position is not illuminated
                dark++;
            } else {
                // Process the previous dark segment
                ans += (dark + 2) / 3;
                dark = 0;
            }
        }

        // Process remaining dark positions
        ans += (dark + 2) / 3;

        return ans;
    }
}