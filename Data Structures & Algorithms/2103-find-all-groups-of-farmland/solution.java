class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length,m = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    int x = i,y = j;
                    for(x = i;x<n && land[x][j] == 1;x++){
                        for(y = j;y<m && land[x][y] == 1;y++){
                            land[x][y] = 0;
                        }
                    }
                    int[] arr = new int[] {i,j,x-1,y-1};
                    ans.add(arr);
                }
            }
        }
        return ans.stream().toArray(int[][] :: new);
    }
}
