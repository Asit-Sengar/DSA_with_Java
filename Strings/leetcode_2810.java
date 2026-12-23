/*
we could have used two pointers and s.setCharAt(index , char) method to
reverse the string
 */
class Solution {
    public static StringBuilder reverse(StringBuilder s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb;
    }

    public String finalString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == 'i') {
                sb = reverse(sb);
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}