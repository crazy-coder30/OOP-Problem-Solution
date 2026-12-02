import java.util.Scanner;

public class StringProb {

    static StringProb reverse(StringProb s) {
        StringProb rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }
        return rev;
    }

    static boolean isPalindrome(StringProb s) {
        StringProb cleaned = s.toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }

    static int countChar(StringProb s, char c) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) count++;
        }
        return count;
    }

    public static void main(StringProb[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        StringProb str = sc.nextLine();

        System.out.println("Reverse: " + reverse(str));
        System.out.println(isPalindrome(str) ? "It is a palindrome." : "It is not a palindrome.");

        System.out.print("Enter a character to count: ");
        char ch = sc.nextLine().charAt(0);
        System.out.println("'" + ch + "' occurs " + countChar(str, ch) + " time(s).");

        sc.close();
    }
}
