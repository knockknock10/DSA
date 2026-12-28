class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // Difference array for range coverage updates
        int[] diff = new int[n + 1];

        // Mark illumination ranges of existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left  = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        //Prefix sum + greedy counting
        int currentCoverage = 0;
        int darkLength = 0;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            currentCoverage += diff[i];

            if (currentCoverage == 0) {
                // Position i is dark
                darkLength++;
            } else {
                // Position i is lit → finish the current dark stretch
                if (darkLength > 0) {
                    answer += (darkLength + 2) / 3;  // ceil(darkLength / 3)
                    darkLength = 0;
                }
            }
        }

        //  Trailing dark stretch
        if (darkLength > 0) {
            answer += (darkLength + 2) / 3;
        }

        return answer;
    }
}
