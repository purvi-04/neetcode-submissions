class Solution {
    public int countSubstrings(String s) 
    {
        int l=s.length();
        int len=0;
        for(int i=0;i<l;i++)
        {
            int a=i;
            int b=i;
            while(a>=0 && b<l && s.charAt(a)==s.charAt(b))
            {
                a--;
                b++;
                len++;
            }
            a=i;
            b=i+1;
            while(a>=0 && b<l && s.charAt(a)==s.charAt(b))
            {
                a--;
                b++;
                len++;
            }
        }
        return len;
    }
}