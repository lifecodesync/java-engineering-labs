import java.util.HashMap;
import java.util.Map;

class IsomorphicStrings {
    static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> m1 = new HashMap<>();
        Map<Character, Integer> m2 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (!m1.getOrDefault(s.charAt(i), -1).equals(m2.getOrDefault(t.charAt(i), -1))) {
                return false;
            }
            m1.put(s.charAt(i), i);
            m2.put(t.charAt(i), i);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isIsomorphic("egg", "add"));
        System.out.println(isIsomorphic("foo", "bar"));
    }
}
