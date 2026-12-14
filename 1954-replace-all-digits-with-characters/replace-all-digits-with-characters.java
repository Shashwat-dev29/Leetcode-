class Solution {
    public String replaceDigits(String s) {
        for(int x=0;x<s.length();x++)
        {
            if(Character.isDigit(s.charAt(x)))
            {
                int p=s.charAt(x)-'0';
                s=s.substring(0,x)+(char)(s.charAt(x-1)+p)+s.substring(x+1,s.length());
            }
        }
        return s;
    }
}