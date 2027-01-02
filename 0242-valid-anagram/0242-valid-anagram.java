class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!=t.length())
        return false;

        int[] hash1 = new int[26];
       // int[] hash2 = new int[26];

        for(int i =0;i<s.length();i++)
        {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            hash1[ch1-'a']++;
            hash1[ch2-'a']--;
        }

        for(int i =0;i<26;i++)
        {
            if(hash1[i]!=0)
            return false;
        }
        
        // for(int i =0;i<t.length();i++)
        // {
            
        //     hash2[ch-'a']++;
        // }

        // for(int i =0;i<26;i++)
        // {
        //     if(hash1[i]!=hash2[i])
        //     return false;
        // }

        return true;
    }
}