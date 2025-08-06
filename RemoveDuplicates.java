import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            boolean isDuplicate = false;
            for (int j = 0; j < result.length(); j++) {
                if (current == result.charAt(j)) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                result += current;
            }
        }

        System.out.println("String after removing duplicates: " + result);
    }
}