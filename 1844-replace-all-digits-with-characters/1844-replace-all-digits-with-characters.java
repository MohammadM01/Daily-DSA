class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length - 1; i += 2) {
            arr[i + 1] = (char) (arr[i] + (arr[i + 1] - '0'));
        }
        return new String(arr);
    }
}