import java.util.Scanner;
public class Palindromecheck {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        String str = input.toLowerCase();
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        if (str.equals(rev)) {
            System.out.println(" string is a palindrome.");
        } else {
            System.out.println(" string is NOT a palindrome.");
        }
    }
}
