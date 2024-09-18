package sprint;

public class PalindromeChecker {
    public static boolean isPalindrome(String text){
        String clean = text.replaceAll("[^a-zA-Z]", "").toLowerCase();
        System.out.println(clean);
        StringBuilder plain = new StringBuilder(clean);
        System.out.println(plain);
        StringBuilder reverse = plain.reverse();
        System.out.println(reverse);
        return (reverse.toString()).equals(clean);
    }
    
}
