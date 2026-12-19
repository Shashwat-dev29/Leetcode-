class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder st=new StringBuilder();
        for(int x=0;x<words.length;x++)
        {
           st.append(words[x]);
           if(s.equals(st.toString()))
           {
            return true;
           }
        }
        return false;
    }
}