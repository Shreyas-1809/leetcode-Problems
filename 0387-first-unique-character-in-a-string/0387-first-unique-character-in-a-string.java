class Solution {
    public int firstUniqChar(String s) {

        int n = s.length();
        int[] hash = new int[26];

        for(int i =0;i<n;i++)
        {
            char ch = s.charAt(i);
            hash[ch-'a']++;
        }
        int index = -1;
        for(int i =0;i<n;i++)
        {
            char ch = s.charAt(i);
            if(hash[ch-'a']==1)
            {
                index = i;
                break;
            }    
        }

        return index;
    }
    }
