import java.util.*;

class Solution {
    public boolean isValid(String code) {
        Stack<String> st = new Stack<>();
        int i = 0;
        int n = code.length();

        while (i < n) {
            if (i > 0 && st.isEmpty()) {
                return false;
            }

            if (code.startsWith("<![CDATA[", i)) {
                if (st.isEmpty()) {
                    return false;
                }

                int j = code.indexOf("]]>", i + 9);

                if (j == -1) {
                    return false;
                }

                i = j + 3;
            }
            else if (code.startsWith("</", i)) {
                int j = code.indexOf('>', i);

                if (j == -1) {
                    return false;
                }

                String tag = code.substring(i + 2, j);

                if (!isValidTag(tag) || st.isEmpty()) {
                    return false;
                }

                if (!st.pop().equals(tag)) {
                    return false;
                }

                i = j + 1;
            }
            else if (code.charAt(i) == '<') {
                int j = code.indexOf('>', i);

                if (j == -1) {
                    return false;
                }

                String tag = code.substring(i + 1, j);

                if (!isValidTag(tag)) {
                    return false;
                }

                st.push(tag);
                i = j + 1;
            }
            else {
                if (st.isEmpty()) {
                    return false;
                }

                i++;
            }
        }

        return st.isEmpty();
    }

    public boolean isValidTag(String tag) {
        if (tag.length() < 1 || tag.length() > 9) {
            return false;
        }

        for (int i = 0; i < tag.length(); i++) {
            if (tag.charAt(i) < 'A' || tag.charAt(i) > 'Z') {
                return false;
            }
        }

        return true;
    }
}