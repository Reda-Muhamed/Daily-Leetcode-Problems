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
        Map<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < lens; i++) {
            Integer temp = mp.get(chars[i]);
            if (temp == null) {
                mp.put(chars[i], 1);
            } else {
                mp.put(chars[i], mp.get(chars[i])+1);
            }
        }
        for (int i =0;i<lens;i++){
            Integer temp = mp.get(chart[i]) ;
            if(temp == null)
                return false;
                mp.put(chart[i], temp - 1);
        }

        Set<Character> keys = mp.keySet();
        for(Character key:keys) {
            if(mp.get(key) != 0) {
                return false;
            }
        }
        return true;

    }
}