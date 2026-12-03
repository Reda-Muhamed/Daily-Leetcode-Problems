import java.util.HashMap;
import java.util.Map;
import java.util.Set;

class Solution {
    public boolean isAnagram(String s, String t) {

        int lens = s.length();
        int lent = t.length();
        char[] chars = new char[lens];
        char[] chart = new char[lens];
        chars = s.toCharArray();
        chart = t.toCharArray();
        if (lens != lent)
            return false;
        int[] count0fLetters = new int[26];
        for (char c:chars){
            count0fLetters[c - 'a']++;
        }
        for(char c:chart) {
            count0fLetters[c-'a']--;

        }
        for (int c: count0fLetters) {
            if (c!=0)
                return false;
        }
        return true;
    }
}