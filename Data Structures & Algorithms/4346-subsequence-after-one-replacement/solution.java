class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),m = t.length();
        if(n>m) return false;
        int a = 0,b = 0;
        for(int i=0;i<m;i++){
            char ch = t.charAt(i);
            b = Math.max(a+1,b<n && ch == s.charAt(b) ? b+1:b);
            if(a<n && ch == s.charAt(a))
                a++;
        }
        return b>=n;

    }
}
