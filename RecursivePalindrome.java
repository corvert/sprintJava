package sprint;

public class RecursivePalindrome {

    public boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        String cleanStr = str.replaceAll("[^a-zA-Z]", "").toLowerCase();
        int n = cleanStr.length();
        if (n == 0) {
            return true;
        }
        return isPalindromeHelper(cleanStr, 0, n - 1);
    }

    private boolean isPalindromeHelper(String str, int start, int end) {

        if (start == end) { // üks sisend
            return true;
        }
        if (str.charAt(start) != str.charAt(end)) { // kui esimene ja viimane tähe ei ole samad
            return false;
        }
        if (start < end + 1) {
            return isPalindromeHelper(str, start + 1, end - 1);

        }
        return true;

    }

}
