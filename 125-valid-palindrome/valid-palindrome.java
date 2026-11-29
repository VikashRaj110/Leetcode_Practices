
class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int l = 0;
        int e = n - 1;

        while (l < e) {

            // Skip non-alphanumeric characters from left
            if (!Character.isLetterOrDigit(s.charAt(l))) {
                l++;
            }

            // Skip non-alphanumeric characters from right
            else if (!Character.isLetterOrDigit(s.charAt(e))) {
                e--;
            }

            // Compare characters ignoring case
            else if (Character.toLowerCase(s.charAt(l)) !=
                     Character.toLowerCase(s.charAt(e))) {
                return false;
            }

            else {
                l++;
                e--;
            }
        }

        return true;
    }
}
