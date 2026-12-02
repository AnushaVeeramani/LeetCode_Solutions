class Solution {
    public int maxNumberOfBalloons(String text) {
        int count[] = new int[26];

        for(int i=0;i<text.length();i++)
        {
            char ch = text.charAt(i);
            count[ch - 'a']++;
        }

        int b = count['b'-'a'];
        int a = count['a'-'a'];
        int l = count['l'-'a']/2;
        int o = count['o'-'a']/2;
        int n = count['n'-'a'];
        
        int ans = Math.min(b, a);
        ans = Math.min(ans, l);
        ans = Math.min(ans, o);
        ans = Math.min(ans, n);

        return ans;
    }
}