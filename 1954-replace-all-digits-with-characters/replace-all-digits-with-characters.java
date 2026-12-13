class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
             sb.append(s.charAt(i));
            if (i % 2 != 0) {
                char prev = sb.charAt(i - 1);
                int shift = s.charAt(i) - '0';
                sb.setCharAt(i, (char) (prev + shift));
            }
        }
        return sb.toString();
    }
}