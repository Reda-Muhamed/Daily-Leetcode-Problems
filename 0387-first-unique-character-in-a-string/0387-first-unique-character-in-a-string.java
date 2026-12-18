import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Set<Integer>>mp = new HashMap<>();
        char[] c = s.toCharArray();
        int len = c.length;
        for(int i = 0; i<len;i++) {
            Set<Integer>ss = new HashSet<>();
            if(mp.get(c[i]) == null){
                ss.add(i);
                mp.put(c[i], ss);
            }else {
                mp.get(c[i]).add(i);
            }
        }
          for(int i = 0; i<len;i++) {
            Set<Integer>ss = mp.get(c[i]);
           if(ss.size()==1) {
                
                Object[] tt = ss.toArray();
                return (int) tt[0];
           }
        }
        
        return -1;
    }
}