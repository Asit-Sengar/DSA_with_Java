
/*
    just use the simple algorithm
 */
class Solution {
    public int minDeletion(String s, int k) {
        int count = 0;
        int freq_arr[] = new int[26];
        for (int i = 0; i < s.length(); i++) {// building the freq array and set
            freq_arr[s.charAt(i) - 'a']++;
        }
        Arrays.sort(freq_arr);
        int distinct = 0;
        for (int i = freq_arr.length - k - 1; i >= 0; i--) {
            count = count + freq_arr[i];
        }
        return count;
    }
}