public class LongestPalindromicSubString {
    static void main(String[] args) {
        String str = "babad";
        String res = longestPalindrome(str);
        System.out.println(res);
    }

    static String longestPalindrome(String str) {
        int n = str.length();
        int maxLen = 1, start = 0;

        for(int i=0; i<n; i++) {
            int first = expand(str, i, i);
            int last = expand(str, i, i+1);

            int len = Math.max(first, last);
            if(len > maxLen) {
                maxLen = len;
                start = i - (len - 1)/2;
            }
        }
        return str.substring(start, start + maxLen);
    }

    static int expand(String str, int left, int right) {
        while (left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }


}
