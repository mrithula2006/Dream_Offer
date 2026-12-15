
class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch != '-') {
                sb.append(Character.toUpperCase(ch));
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < sb.length(); i++) {
            if (i > 0 && (sb.length() - i) % k == 0) {
                result.append('-');
            }

            result.append(sb.charAt(i));
        }

        return result.toString();
    }
}
