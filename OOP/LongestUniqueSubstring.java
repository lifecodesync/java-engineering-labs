import java.util.HashSet;

class LongestUniqueSubstring {
    static int lengthOfLongest(String s) {
        if (s == null) {
            throw new IllegalArgumentException("String cannot be null");
        }
        HashSet<Character> window = new HashSet<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            while (!window.add(s.charAt(right))) {
                window.remove(s.charAt(left));
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongest("abcabcbb")); // 3
        System.out.println(lengthOfLongest("bbbbb"));    // 1
        System.out.println(lengthOfLongest("pwwkew"));   // 3
    }
}
