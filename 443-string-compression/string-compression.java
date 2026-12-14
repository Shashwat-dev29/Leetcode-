// class Solution {
//     public int compress(char[] chars) {
//         char ch=chars[0];
//         int count=1;
//         StringBuilder ans=new StringBuilder();
//         for(int x=1;x<chars.length;x++)
//         {
//           if(chars[x]==ch)
//           {
//             count++;
//           }
//           else
//           {
//             ans.append(ch);
//             ans.append(count);
//             count=1;
//             ch=chars[x];
//           }
//         }
//         return ans.toString().length();
//     }
// }



class Solution {
    public int compress(char[] chars) {
        char ch = chars[0];
        int count = 1;
        StringBuilder ans = new StringBuilder();
        
        for (int x = 1; x < chars.length; x++) {
            if (chars[x] == ch) {
                count++;
            } else {
                ans.append(ch);
                if (count > 1) ans.append(count); 
                count = 1;
                ch = chars[x];
            }
        }
        
        ans.append(ch);
        if (count > 1) ans.append(count);
        
        for (int i = 0; i < ans.length(); i++) {
            chars[i] = ans.charAt(i);
        }
        
        return ans.length();
    }
}
