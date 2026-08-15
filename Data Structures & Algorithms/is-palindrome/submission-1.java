class Solution {
    public boolean isPalindrome(String s) 
    {    
        int a=0;
        int b=s.length()-1;
        while(a<b)
        {
            if(!(Character.isLetter(s.charAt(a)) || Character.isDigit(s.charAt(a)) ) )
            {
                a++;
                continue;
            }
            if(!(Character.isLetter(s.charAt(b)) || Character.isDigit(s.charAt(b)) ) )
            {
                b--;
                continue;
            }
            else if((Character.toLowerCase(s.charAt(a)) == Character.toLowerCase(s.charAt(b))))
            {
                a++;
                b--;
                continue;
            }
            else
            return false;
        }
        return true;
    }
}
