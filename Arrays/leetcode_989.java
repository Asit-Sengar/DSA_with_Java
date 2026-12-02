
//we cannot do it in the simple way so we have to add them
//element wise
import java.util.*;

class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        int temp = k;
        int carry = 0;
        int i = num.length - 1;
        while (i >= 0 || carry > 0 || temp > 0) {
            int sum = carry;
            if (i >= 0) {
                sum = sum + num[i];
            }
            sum = sum + temp % 10;
            list.add(sum % 10);
            temp = temp / 10;
            i--;
            carry = sum / 10;
        }
        Collections.reverse(list);
        return list;

    }
}