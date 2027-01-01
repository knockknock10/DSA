class Solution {
    public int findCenter(int[][] edges) {
        int[] f = edges[0];
        int[] s = edges[1];
        return (f[0]==s[0] || f[0]==s[1])? f[0]:f[1];
    }
}
