public class leetcode_43 {

    public static int helper(String s) {
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            num = num * 10 + (s.charAt(i) - '0');
        }
        return num;
    }

    public static void main(String[] args) {
        String s = "456";
        int a = helper(s);
        System.out.println(a);

    }

}
