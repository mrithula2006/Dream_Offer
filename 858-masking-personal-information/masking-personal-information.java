class Solution {
    public String maskPII(String s) {
        s = s.toLowerCase();

        if (s.contains("@")) {
            int i = s.indexOf('@');
            return s.charAt(0) + "*****" + s.substring(i - 1);
        }

        String digits = "";

        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                digits += s.charAt(i);
            }
        }

        int n = digits.length();

        String last = digits.substring(n - 4);

        if (n == 10) {
            return "***-***-" + last;
        }

        return "+" + "*".repeat(n - 10) + "-***-***-" + last;
    }
}