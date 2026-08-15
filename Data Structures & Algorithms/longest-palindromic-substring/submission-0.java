class Solution {
    public String longestPalindrome(String s) 
    {
        int l=s.length();
        int len=0;
        int max=0;
        String sen="";
        for(int i=0;i<l;i++)
        {
            int a=i;
            int b=i;
            while(a>=0 && b<l && s.charAt(a)==s.charAt(b))
            {
                a--;
                b++;
            }
            if(b-a-1>max)
            {
                max=b-a-1;
                sen=s.substring(a+1,b);
            }
            a=i;
            b=i+1;
            while(a>=0 && b<l && s.charAt(a)==s.charAt(b))
            {
                a--;
                b++;
            }
            if(b-a-1>max)
            {
                max=b-a-1;
                sen=s.substring(a+1,b);
            }
        }
        return sen;
    }
}
