class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> ans = new HashMap<>();
        for(String str:arr) ans.put(str,ans.getOrDefault(str,0)+1);
        for(String str:arr){
            if(ans.get(str)==1){
                k--;
            }if(k==0){return str;}
        }
        return "";
    }
}
