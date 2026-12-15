class Solution {
    public String longestPalindrome(String s) {
        String best = "";
        for (int i = 0; i < s.length(); i++) {
            String odd  = search(s, i, i);
            String even = search(s, i, i + 1);
            if (odd.length()  > best.length()) best = odd;
            if (even.length() > best.length()) best = even;
        }
        return best;
    }

    public static String search(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return s.substring(left + 1, right); 
    }
}
