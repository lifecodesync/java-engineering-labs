import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class EncodeDecodeStrings {
    static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    static List<String> decode(String s) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int hash = s.indexOf('#', i);
            int len = Integer.parseInt(s.substring(i, hash));
            res.add(s.substring(hash + 1, hash + 1 + len));
            i = hash + 1 + len;
        }
        return res;
    }

    public static void main(String[] args) {
        String enc = encode(Arrays.asList("pay", "core#1", "upi"));
        System.out.println(decode(enc));
    }
}
