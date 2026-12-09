import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int len0fS = s.length();
        int len0fSub = sub.length();

        char[] ss = new char[len0fS];
        ss = s.toCharArray();

        Map<Character,Set<Character>> mp = new HashMap<Character,Set<Character>>();
        for(char[] ll : mappings) {
            if(mp.get(ll[0]) == null) {
                mp.put(ll[0], new HashSet<Character>());
            }
            mp.get(ll[0]).add(ll[1]);
        }

        int counter = 0;
        boolean res = true;

        for (int i = 0; i <= len0fS - len0fSub; i++) {
            counter = i + len0fSub;
            int subCounter = 0;
            res = true;
            for (int j = i; j < counter; j++) {
                char curentCharInSub = sub.charAt(subCounter++);
                if(ss[j] == curentCharInSub) {
                    continue;
                }
                Set<Character> ls = new HashSet<>();
                ls = mp.get(curentCharInSub);
                if(ls == null) {
                    res = false;
                    break;
                }
                if (!ls.contains(ss[j])) {
                    res = false;
                    break;
                }
            }
            if(res == true)
                return true;
        }

        return false;
    }
}