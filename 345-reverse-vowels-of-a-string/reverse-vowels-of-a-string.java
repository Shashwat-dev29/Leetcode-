class Solution {
    public String reverseVowels(String s) {
       List<Character>list=new ArrayList<>();
       for(int x=0;x<s.length();x++)
       {
        char ch=Character.toUpperCase(s.charAt(x));
        if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
        {
            list.add(s.charAt(x));
        }
       }
       for(int x=0;x<s.length();x++)
       {
       char ch=Character.toUpperCase(s.charAt(x));
        if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
        {
            String str=s.substring(0,x);
            String st=s.substring(x+1,s.length());
            s=str+list.get(list.size()-1)+st;
            list.removeLast();
        }
        
       }
        return s;
    }
}