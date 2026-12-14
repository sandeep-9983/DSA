
class Solution {
    public String replaceDigits(String s) {

        char[] arr = s.toCharArray();

        int n = arr.length;

        for (int i = 0; i < n - 1; i += 2) {
            char c = arr[i];

            arr[i + 1] = (char)(c + (arr[i + 1] - '0'));
        }

        return new String(arr);
    }
}
