class Solution {
    public String shiftingLetters(String s, int[] arr) {
        StringBuilder sb = new StringBuilder();
        int suffixShift = 0;

        for (int i = arr.length - 1; i >= 0; i--) {
            suffixShift = (suffixShift + arr[i] % 26) % 26;
            int f = ((s.charAt(i) - 'a') + suffixShift) % 26;
            sb.append((char) ('a' + f));
        }

        return sb.reverse().toString();
    }
}