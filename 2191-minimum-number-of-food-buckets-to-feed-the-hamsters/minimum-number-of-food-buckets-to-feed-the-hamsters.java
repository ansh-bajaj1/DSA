
class Solution {
    public int minimumBuckets(String s) {
        int c = 0;
        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == 'H') {
                if (i > 0 && sb.charAt(i - 1) == 'B') {
                    continue;
                }

                if (i + 1 < sb.length() && sb.charAt(i + 1) == '.') {
                    sb.setCharAt(i + 1, 'B');
                    c++;
                }
                else if (i > 0 && sb.charAt(i - 1) == '.') {
                    sb.setCharAt(i - 1, 'B');
                    c++;
                }
                else {
                    return -1;
                }
            }
        }
        return c;
    }
}
