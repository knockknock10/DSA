class Solution {
    public int countPyramids(int[][] grid) {
        int[][] flip = grid.clone();
        Collections.reverse(Arrays.asList(flip));
        return count(grid)+count(flip);
    }
    private int count(int[][] g){
        int n = g[0].length,ans = 0;
        int pre[] = new int[n],curr[] = new int[n];
        for(int[] i:g){
            curr[0] = i[0];
            curr[n-1] = i[n-1];
            for(int c = 1;c<n-1;c++){
                int above = Math.min(pre[c],Math.min(pre[c-1],pre[c+1]));
                curr[c] = i[c]*(above+1);
                ans+=i[c]*above;
            }
            int[] tmp = pre;
            pre = curr;
            curr = tmp;
        }
        return ans;
    }
}
