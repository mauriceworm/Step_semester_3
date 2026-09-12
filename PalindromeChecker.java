public class PalindromeChecker {

    static boolean isPalindromeIterative(String text) {
        int left = 0, right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    static boolean isPalindromeRecursive(String text) {
        if (text.length() <= 1) return true;
        if (text.charAt(0) != text.charAt(text.length() - 1)) return false;
        return isPalindromeRecursive(text.substring(1, text.length() - 1));
    }

    static boolean isPalindromeArrayReversal(String text) {
        char[] original = text.toCharArray();
        char[] reversed = new char[original.length];
        for (int i = 0; i < original.length; i++) {
            reversed[i] = original[original.length - 1 - i];
        }
        return new String(original).equals(new String(reversed));
    }

    public static void main(String[] args) {
        String[] tests = {"madam", "hello"};
        for (String t : tests) {
            String it = isPalindromeIterative(t) ? "Palindrome" : "Not Palindrome";
            String rec = isPalindromeRecursive(t) ? "Palindrome" : "Not Palindrome";
            String arr = isPalindromeArrayReversal(t) ? "Palindrome" : "Not Palindrome";
            System.out.println("Iterative: " + it + " | Recursive: " + rec + " | Array Reversal: " + arr);
        }
    }
}
