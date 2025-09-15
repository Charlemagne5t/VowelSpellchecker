import java.util.*;

class Solution {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> set1 = new HashSet<>();
        for (String s : wordlist) {
            set1.add(s);
        }
        Map<String, String> map2 = new HashMap<>();
        for (String s : wordlist) {
            if (!map2.containsKey(s.toLowerCase())) {
                map2.put(s.toLowerCase(), s);
            }
        }
        Map<String, String> map3 = new HashMap<>();
        for (String s : wordlist) {
            if (!map3.containsKey(toStr(s))) {
                map3.put(toStr(s), s);
            }
        }

        String[] res = new String[queries.length];
        int i = 0;
        for (String s : queries) {
            if (set1.contains(s)) {
                res[i] = s;
            } else if (map2.containsKey(s.toLowerCase())) {
                res[i] = map2.get(s.toLowerCase());
            } else if (map3.containsKey(toStr(s))) {
                res[i] = map3.get(toStr(s));
            } else res[i] = "";

            i++;
        }
        return res;
    }


    String toStr(String s) {
        StringBuilder sb = new StringBuilder();
        String st = s.toLowerCase();
        for (int i = 0; i < st.length(); i++) {
            if ("aeiou".indexOf(st.charAt(i)) > -1) {
                sb.append("*");
            } else sb.append(st.charAt(i));
        }

        return sb.toString();
    }
}