import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine().toLowerCase().replaceAll("\\s", "");
        System.out.print("Enter second string: ");
        String str2 = sc.nextLine().toLowerCase().replaceAll("\\s", "");
        if (str1.length() != str2.length()) {
            System.out.println("Not anagrams");
            return;
        }
        int[] count = new int[26];

        for (int i = 0; i < str1.length(); i++) {
            count[str1.charAt(i) - 'a']++; 
            count[str2.charAt(i) - 'a']--; 
        }
        for (int c : count) {
            if (c != 0) {
                System.out.println("Not anagrams");
                return;
            }
        }

        System.out.println("Anagrams");
    }
}
