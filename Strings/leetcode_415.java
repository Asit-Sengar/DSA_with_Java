/*
    we cant make the number from string and hence we have to go
    to the old school methods
 */
class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder sb = new StringBuilder();
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum = sum + num1.charAt(i) - '0';
                i = i - 1;
            }
            if (j >= 0) {
                sum = sum + num2.charAt(j) - '0';
                j = j - 1;
            }
            sb.append(sum % 10);
            carry = sum / 10;
        }
        return sb.reverse().toString();
    }
}