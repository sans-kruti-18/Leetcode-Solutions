class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Calculate illuminated positions
        boolean[] visible = new boolean[n];
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            visible[i] = coverage > 0;
        }

        // Step 3: Greedily install additional bulbs
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (!visible[i]) {

                count++;

                // New bulb covers i, i+1, i+2
                // whenever those positions exist
                i += 2;
            }
        }

        return count;
    }
}