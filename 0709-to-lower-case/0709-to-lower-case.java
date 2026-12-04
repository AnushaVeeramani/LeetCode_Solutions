class Solution {
    public String toLowerCase(String s) {
        String res = "";

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);

            res = res + Character.toLowerCase(ch);
        }
        return res;
    }
}